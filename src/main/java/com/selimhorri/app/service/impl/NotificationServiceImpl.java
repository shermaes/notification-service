package com.selimhorri.app.service.impl;

import java.time.Instant;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.stream.Collectors;

import javax.transaction.Transactional;

import org.springframework.stereotype.Service;

import com.selimhorri.app.constant.AppConstant;
import com.selimhorri.app.domain.Notification;
import com.selimhorri.app.dto.NotificationDto;
import com.selimhorri.app.dto.NotificationResponseDto;
import com.selimhorri.app.dto.event.payment.PaymentEventDto;
import com.selimhorri.app.dto.event.payment.PaymentEventPayloadDto;
import com.selimhorri.app.dto.event.shipping.ShippingEventDto;
import com.selimhorri.app.dto.event.shipping.ShippingEventPayloadDto;
import com.selimhorri.app.exception.wrapper.NotificationNotFoundException;
import com.selimhorri.app.helper.NotificationMappingHelper;
import com.selimhorri.app.repository.NotificationRepository;
import com.selimhorri.app.service.NotificationService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Transactional
@Slf4j
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

	private final NotificationRepository notificationRepository;

	@Override
	public List<NotificationDto> findAll() {
		log.info("*** NotificationDto List, service; fetch all notifications *");
		return this.notificationRepository.findAll()
				.stream()
				.map(NotificationMappingHelper::map)
				.collect(Collectors.toUnmodifiableList());
	}

	@Override
	public NotificationResponseDto findById(final Integer notificationId) {
		log.info("*** NotificationResponseDto, service; fetch notification by id *");
		return this.notificationRepository.findById(notificationId)
				.map(this::successResponse)
				.orElseThrow(() -> new NotificationNotFoundException(
						String.format("Notification with id: %d not found", notificationId)));
	}

	@Override
	public NotificationResponseDto findLatest() {
		log.info("*** NotificationResponseDto, service; fetch latest notification *");
		return this.notificationRepository.findTopByOrderByNotificationIdDesc()
				.map(this::successResponse)
				.orElseThrow(() -> new NotificationNotFoundException("No notifications generated yet"));
	}

	@Override
	public NotificationResponseDto processPaymentEvent(final PaymentEventDto paymentEventDto) {
		log.info("*** NotificationResponseDto, service; process payment event *");
		final PaymentEventPayloadDto payload = paymentEventDto.getPayload();
		final String paymentStatus = payload != null ? payload.getPaymentStatus() : null;

		final Notification saved = this.notificationRepository.save(buildNotification(
				paymentEventDto.getEventId(),
				paymentEventDto.getEventType(),
				paymentEventDto.getEventVersion(),
				paymentEventDto.getOccurredAt(),
				paymentEventDto.getSource(),
				paymentEventDto.getCorrelationId(),
				paymentEventDto.getPartitionKey(),
				payload != null ? payload.getOrderId() : null,
				payload != null ? payload.getUserId() : null,
				buildPaymentTemplateCode(paymentStatus),
				String.format("Notification generated from payment event (%s)", safeUpper(paymentStatus))));

		return successResponse(saved);
	}

	@Override
	public NotificationResponseDto processShippingEvent(final ShippingEventDto shippingEventDto) {
		log.info("*** NotificationResponseDto, service; process shipping event *");
		final ShippingEventPayloadDto payload = shippingEventDto.getPayload();
		final String shippingStatus = payload != null ? payload.getShippingStatus() : null;

		final Notification saved = this.notificationRepository.save(buildNotification(
				shippingEventDto.getEventId(),
				shippingEventDto.getEventType(),
				shippingEventDto.getEventVersion(),
				shippingEventDto.getOccurredAt(),
				shippingEventDto.getSource(),
				shippingEventDto.getCorrelationId(),
				shippingEventDto.getPartitionKey(),
				payload != null ? payload.getOrderId() : null,
				payload != null ? payload.getUserId() : null,
				buildShippingTemplateCode(shippingStatus),
				String.format("Notification generated from shipping event (%s)", safeUpper(shippingStatus))));

		return successResponse(saved);
	}

	private Notification buildNotification(
			final String eventId,
			final String eventType,
			final String eventVersion,
			final Instant occurredAt,
			final String source,
			final String correlationId,
			final String partitionKey,
			final Integer orderId,
			final Integer userId,
			final String templateCode,
			final String message) {

		final Instant now = Instant.now();
		final Notification notification = Notification.builder()
				.eventId(eventId)
				.eventType(eventType)
				.eventVersion(eventVersion)
				.occurredAt(occurredAt)
				.source(source)
				.correlationId(correlationId)
				.partitionKey(partitionKey)
				.orderId(orderId)
				.userId(userId)
				.channel(AppConstant.DEFAULT_CHANNEL)
				.recipientEmail(resolveRecipientEmail(userId))
				.templateCode(templateCode)
				.providerMessageId(UUID.randomUUID().toString())
				.sentAt(now)
				.status("SUCCESS")
				.message(message)
				.build();
		notification.setCreatedAt(now);
		notification.setUpdatedAt(now);
		return notification;
	}

	private NotificationResponseDto successResponse(final Notification notification) {
		return NotificationResponseDto.builder()
				.status(notification.getStatus())
				.message(notification.getMessage())
				.data(NotificationMappingHelper.map(notification))
				.build();
	}

	private String resolveRecipientEmail(final Integer userId) {
		return String.format("user-%s@example.com", userId == null ? "unknown" : userId);
	}

	private String buildPaymentTemplateCode(final String paymentStatus) {
		if (paymentStatus == null) {
			return "PAYMENT_UNKNOWN_EMAIL";
		}
		switch (paymentStatus.toUpperCase(Locale.ROOT)) {
		case "PROCESSED":
		case "SUCCESS":
		case "PAID":
			return "PAYMENT_SUCCESS_EMAIL";
		case "FAILED":
		case "DECLINED":
			return "PAYMENT_FAILED_EMAIL";
		default:
			return "PAYMENT_STATUS_UPDATE_EMAIL";
		}
	}

	private String buildShippingTemplateCode(final String shippingStatus) {
		if (shippingStatus == null) {
			return "SHIPPING_UNKNOWN_EMAIL";
		}
		switch (shippingStatus.toUpperCase(Locale.ROOT)) {
		case "SHIPPED":
			return "SHIPPING_SHIPPED_EMAIL";
		case "IN_TRANSIT":
			return "SHIPPING_IN_TRANSIT_EMAIL";
		case "DELIVERED":
			return "SHIPPING_DELIVERED_EMAIL";
		default:
			return "SHIPPING_STATUS_UPDATE_EMAIL";
		}
	}

	private String safeUpper(final String value) {
		return value == null ? "UNKNOWN" : value.toUpperCase(Locale.ROOT);
	}
}

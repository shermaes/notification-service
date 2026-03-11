package com.selimhorri.app.messaging;

import io.awspring.cloud.messaging.listener.annotation.SqsListener;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.selimhorri.app.dto.event.payment.PaymentEventDto;
import com.selimhorri.app.dto.event.shipping.ShippingEventDto;
import com.selimhorri.app.service.NotificationService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class NotificationEventListener {

	private final ObjectMapper objectMapper;
	private final NotificationService notificationService;

	@SqsListener("${app.sqs.queues.payment-events:biostock-payment-events}")
	public void onPaymentEvent(final String rawMessage) {
		log.info("*** payment.events listener; message received *");
		this.notificationService.processPaymentEvent(parse(rawMessage, PaymentEventDto.class));
	}

	@SqsListener("${app.sqs.queues.shipping-events:biostock-shipping-events}")
	public void onShippingEvent(final String rawMessage) {
		log.info("*** shipping.events listener; message received *");
		this.notificationService.processShippingEvent(parse(rawMessage, ShippingEventDto.class));
	}

	private <T> T parse(final String rawMessage, final Class<T> targetClass) {
		try {
			return this.objectMapper.readValue(rawMessage, targetClass);
		} catch (final JsonProcessingException e) {
			throw new IllegalStateException("Unable to parse inbound event message", e);
		}
	}
}

package com.selimhorri.app.resource;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.selimhorri.app.dto.NotificationDto;
import com.selimhorri.app.dto.NotificationResponseDto;
import com.selimhorri.app.dto.event.payment.PaymentEventDto;
import com.selimhorri.app.dto.event.shipping.ShippingEventDto;
import com.selimhorri.app.dto.response.collection.DtoCollectionResponse;
import com.selimhorri.app.service.NotificationService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/notifications")
@Slf4j
@RequiredArgsConstructor
public class NotificationResource {

	private final NotificationService notificationService;

	@GetMapping
	public ResponseEntity<DtoCollectionResponse<NotificationDto>> findAll() {
		log.info("*** NotificationDto List, controller; fetch all notifications *");
		return ResponseEntity.ok(new DtoCollectionResponse<>(this.notificationService.findAll()));
	}

	@GetMapping("/{notificationId}")
	public ResponseEntity<NotificationResponseDto> findById(
			@PathVariable("notificationId")
			@NotBlank(message = "Input must not be blank")
			@Valid final String notificationId) {
		log.info("*** NotificationResponseDto, resource; fetch notification by id *");
		return ResponseEntity.ok(this.notificationService.findById(Integer.parseInt(notificationId)));
	}

	@GetMapping("/latest")
	public ResponseEntity<NotificationResponseDto> findLatest() {
		log.info("*** NotificationResponseDto, resource; fetch latest notification *");
		return ResponseEntity.ok(this.notificationService.findLatest());
	}

	@PostMapping("/events/payment")
	public ResponseEntity<NotificationResponseDto> processPaymentEvent(
			@RequestBody
			@NotNull(message = "Input must not be NULL")
			@Valid final PaymentEventDto paymentEventDto) {
		log.info("*** NotificationResponseDto, resource; process payment event *");
		return ResponseEntity.ok(this.notificationService.processPaymentEvent(paymentEventDto));
	}

	@PostMapping("/events/shipping")
	public ResponseEntity<NotificationResponseDto> processShippingEvent(
			@RequestBody
			@NotNull(message = "Input must not be NULL")
			@Valid final ShippingEventDto shippingEventDto) {
		log.info("*** NotificationResponseDto, resource; process shipping event *");
		return ResponseEntity.ok(this.notificationService.processShippingEvent(shippingEventDto));
	}
}

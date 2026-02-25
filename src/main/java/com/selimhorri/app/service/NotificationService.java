package com.selimhorri.app.service;

import java.util.List;

import com.selimhorri.app.dto.NotificationDto;
import com.selimhorri.app.dto.NotificationResponseDto;
import com.selimhorri.app.dto.event.payment.PaymentEventDto;
import com.selimhorri.app.dto.event.shipping.ShippingEventDto;

public interface NotificationService {

	List<NotificationDto> findAll();

	NotificationResponseDto findById(Integer notificationId);

	NotificationResponseDto findLatest();

	NotificationResponseDto processPaymentEvent(PaymentEventDto paymentEventDto);

	NotificationResponseDto processShippingEvent(ShippingEventDto shippingEventDto);
}

package com.selimhorri.app.helper;

import com.selimhorri.app.domain.Notification;
import com.selimhorri.app.dto.NotificationDto;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public abstract class NotificationMappingHelper {

	public static NotificationDto map(final Notification n) {
		return NotificationDto.builder()
				.notificationId(n.getNotificationId())
				.eventType(n.getEventType())
				.orderId(n.getOrderId())
				.userId(n.getUserId())
				.channel(n.getChannel())
				.recipientEmail(n.getRecipientEmail())
				.templateCode(n.getTemplateCode())
				.providerMessageId(n.getProviderMessageId())
				.sentAt(n.getSentAt())
				.build();
	}
}

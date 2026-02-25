package com.selimhorri.app.dto;

import java.io.Serializable;
import java.time.Instant;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class NotificationDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private Integer notificationId;
	private String eventType;
	private Integer orderId;
	private Integer userId;
	private String channel;
	private String recipientEmail;
	private String templateCode;
	private String providerMessageId;
	private Instant sentAt;
}

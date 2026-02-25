package com.selimhorri.app.domain;

import java.io.Serializable;
import java.time.Instant;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "notifications")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
public final class Notification extends AbstractMappedEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "notification_id", unique = true, nullable = false, updatable = false)
	private Integer notificationId;

	@Column(name = "event_id", length = 120)
	private String eventId;

	@Column(name = "event_type", length = 120)
	private String eventType;

	@Column(name = "event_version", length = 50)
	private String eventVersion;

	@Column(name = "occurred_at")
	private Instant occurredAt;

	@Column(name = "source", length = 120)
	private String source;

	@Column(name = "correlation_id", length = 120)
	private String correlationId;

	@Column(name = "partition_key", length = 120)
	private String partitionKey;

	@Column(name = "order_id")
	private Integer orderId;

	@Column(name = "user_id")
	private Integer userId;

	@Column(name = "channel", length = 30)
	private String channel;

	@Column(name = "recipient_email", length = 200)
	private String recipientEmail;

	@Column(name = "template_code", length = 120)
	private String templateCode;

	@Column(name = "provider_message_id", length = 120)
	private String providerMessageId;

	@Column(name = "sent_at")
	private Instant sentAt;

	@Column(name = "status", length = 30)
	private String status;

	@Column(name = "message", length = 400)
	private String message;
}

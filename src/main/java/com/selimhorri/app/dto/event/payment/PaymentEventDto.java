package com.selimhorri.app.dto.event.payment;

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
public class PaymentEventDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String eventId;
	private String eventType;
	private String eventVersion;
	private Instant occurredAt;
	private String source;
	private String correlationId;
	private String partitionKey;
	private PaymentEventPayloadDto payload;
}

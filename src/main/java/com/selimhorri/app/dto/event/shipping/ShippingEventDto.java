package com.selimhorri.app.dto.event.shipping;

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
public class ShippingEventDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String eventId;
	private String eventType;
	private String eventVersion;
	private Instant occurredAt;
	private String source;
	private String correlationId;
	private String partitionKey;
	private ShippingEventPayloadDto payload;
}

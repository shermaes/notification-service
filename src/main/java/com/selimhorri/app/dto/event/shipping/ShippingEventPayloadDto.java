package com.selimhorri.app.dto.event.shipping;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ShippingEventPayloadDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private Integer orderId;
	private Integer userId;
	private Integer shipmentId;
	private String shippingStatus;
	private String carrier;
	private String trackingNumber;
	private String estimatedDeliveryDate;
}

package com.selimhorri.app.dto.event.payment;

import java.io.Serializable;
import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class PaymentEventPayloadDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private Integer orderId;
	private Integer userId;
	private Integer paymentId;
	private String paymentStatus;
	private BigDecimal amount;
	private String currency;
	private String failureCode;
	private String failureReason;
}

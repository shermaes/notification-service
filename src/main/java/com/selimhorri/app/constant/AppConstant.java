package com.selimhorri.app.constant;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public abstract class AppConstant {

	public static final String LOCAL_DATE_FORMAT = "dd-MM-yyyy";
	public static final String LOCAL_DATE_TIME_FORMAT = "dd-MM-yyyy__HH:mm:ss:SSSSSS";
	public static final String ZONED_DATE_TIME_FORMAT = "dd-MM-yyyy__HH:mm:ss:SSSSSS";
	public static final String INSTANT_FORMAT = "dd-MM-yyyy__HH:mm:ss:SSSSSS";
	public static final String DEFAULT_CHANNEL = "EMAIL";

	@NoArgsConstructor(access = AccessLevel.PRIVATE)
	public abstract class KafkaTopics {
		public static final String PAYMENT_EVENTS = "payment.events";
		public static final String SHIPPING_EVENTS = "shipping.events";
	}
}

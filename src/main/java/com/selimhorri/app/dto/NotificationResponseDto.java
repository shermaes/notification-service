package com.selimhorri.app.dto;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class NotificationResponseDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String status;
	private String message;
	private NotificationDto data;
}

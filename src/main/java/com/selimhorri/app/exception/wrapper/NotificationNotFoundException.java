package com.selimhorri.app.exception.wrapper;

public class NotificationNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public NotificationNotFoundException() {
		super();
	}

	public NotificationNotFoundException(final String message, final Throwable cause) {
		super(message, cause);
	}

	public NotificationNotFoundException(final String message) {
		super(message);
	}

	public NotificationNotFoundException(final Throwable cause) {
		super(cause);
	}
}

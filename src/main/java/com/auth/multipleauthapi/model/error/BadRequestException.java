package com.auth.multipleauthapi.model.error;

public class BadRequestException extends RuntimeException {

	private static final long serialVersionUID = 7254554239269200343L;

	public BadRequestException(String message) {
		super(message);
	}
}
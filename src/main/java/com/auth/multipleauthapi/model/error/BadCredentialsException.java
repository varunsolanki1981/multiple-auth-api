package com.auth.multipleauthapi.model.error;

public class BadCredentialsException extends RuntimeException {

	private static final long serialVersionUID = 4439282021216143814L;

	public BadCredentialsException(String message) {
		super(message);
	}
}

package com.auth.multipleauthapi.model.error;

public class UserNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 5787124701075308896L;

	public UserNotFoundException(String message) {
		super(message);
	}
}

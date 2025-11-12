package com.auth.multipleauthapi.model.error;

public class ResourceNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 6926544788840790882L;

	public ResourceNotFoundException(String message) {
		super(message);
	}
}

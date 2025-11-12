package com.auth.multipleauthapi.model.error;

public class OAuth2AuthenticationProcessingException extends RuntimeException {

	private static final long serialVersionUID = 6736764975601757282L;

	public OAuth2AuthenticationProcessingException(String message) {
		super(message);
	}
}

package com.auth.multipleauthapi.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.auth.multipleauthapi.model.entity.User;
import com.auth.multipleauthapi.model.error.BadCredentialsException;
import com.auth.multipleauthapi.model.error.UserNotFoundException;
import com.auth.multipleauthapi.model.payload.LoginRequest;
import com.auth.multipleauthapi.model.payload.LoginResponse;
import com.auth.multipleauthapi.repository.UserRepository;
import com.auth.multipleauthapi.security.TokenProvider;

@Slf4j
@Service
@RequiredArgsConstructor
public class LoginService {
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private TokenProvider tokenProvider;

	public LoginResponse login(LoginRequest loginRequest) {
		log.debug("Login request: {}", loginRequest);
		Authentication authentication;

		User user = userRepository.findByEmail(loginRequest.getEmail()).orElseThrow(() -> new UserNotFoundException("Email not registered by administrator yet."));

		if (StringUtils.isEmpty(user.getPassword())) {
			user.setPassword(passwordEncoder.encode(loginRequest.getPassword()));
			userRepository.saveAndFlush(user);
		}

		try {
			authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));
		} catch (AuthenticationException ex) {
			throw new BadCredentialsException("Invalid email or password.");
		}

		SecurityContextHolder.getContext().setAuthentication(authentication);

		String token = tokenProvider.createToken(authentication);
		return new LoginResponse(token);
	}
}

package com.auth.multipleauthapi.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.auth.multipleauthapi.model.entity.User;
import com.auth.multipleauthapi.model.payload.UserResponse;
import com.auth.multipleauthapi.repository.UserRepository;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {
	
	@Autowired
	private UserRepository userRepository;

	public UserResponse getUserInfoById(Long id) {
		log.debug("Getting user info by id: {}", id);
		User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found with ID: %s.".formatted(id)));
		return UserMapper.mapToUserResponse(user);
	}
}

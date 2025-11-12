package com.auth.multipleauthapi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.auth.multipleauthapi.model.payload.UserResponse;
import com.auth.multipleauthapi.security.CurrentUser;
import com.auth.multipleauthapi.security.UserPrincipal;
import com.auth.multipleauthapi.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	private UserService userService;

	@GetMapping("/me")
	public ResponseEntity<UserResponse> getCurrentUser(@CurrentUser UserPrincipal userPrincipal) {
		return ResponseEntity.ok(userService.getUserInfoById(userPrincipal.getId()));
	}

}
package com.auth.multipleauthapi.service;

import com.auth.multipleauthapi.model.entity.User;
import com.auth.multipleauthapi.model.payload.UserResponse;

public class UserMapper {

	public static UserResponse mapToUserResponse(User user) {
		UserResponse userResponse = new UserResponse();
		userResponse.setId(user.getId());
		userResponse.setEmail(user.getEmail());
		userResponse.setFirstname(user.getFirstname());
		userResponse.setLastname(user.getLastname());
		return userResponse;
	}

}

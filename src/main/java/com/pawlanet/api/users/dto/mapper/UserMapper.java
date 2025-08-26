package com.pawlanet.api.users.dto.mapper;

import org.springframework.stereotype.Component;

import com.pawlanet.api.users.dto.request.CreateUserRequest;
import com.pawlanet.api.users.dto.response.UserResponse;
import com.pawlanet.api.users.entity.UserEntity;

@Component
public class UserMapper   {
	public UserResponse toResponse(UserEntity user) {
	    return UserResponse.builder()
	        .id(user.getId())
	        .firstName(user.getFirstName())
	        .lastName(user.getLastName())
	        .email(user.getEmail())
	        .status(user.getStatus()) // Enum to String conversion
	        .build();
	}
    
    
}

// Summary DTO for list views


// Update request DTO

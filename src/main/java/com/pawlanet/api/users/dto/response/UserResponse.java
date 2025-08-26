package com.pawlanet.api.users.dto.response;

import java.time.LocalDateTime;

import com.pawlanet.api.users.entity.UserEntity.UserStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {
	private Long id;
	private String firstName;
	private String lastName;
	private String email;
	private String phone;
	private UserStatus status;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	private LocalDateTime lastLoginAt;
}

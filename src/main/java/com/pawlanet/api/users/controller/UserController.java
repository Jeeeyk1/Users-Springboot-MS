package com.pawlanet.api.users.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pawlanet.api.users.dto.request.CreateUserRequest;
import com.pawlanet.api.users.dto.response.ApiResponse;
import com.pawlanet.api.users.dto.response.UserResponse;
import com.pawlanet.api.users.services.UserService;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/users")
@Validated
@Slf4j
public class UserController {

	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	@PostMapping("/user/create")
	public ResponseEntity<ApiResponse<UserResponse>> createUser(@Valid @RequestBody CreateUserRequest request) {

		UserResponse user = userService.createUser(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success("User created successfully", user));
	}
	
	@GetMapping("/user/get-all")
	public ResponseEntity<ApiResponse<List<UserResponse>>> getALlUsers(){	
		
		List<UserResponse> users = userService.getAllUsers();
		
		return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("User fetched successfully", users));

	}
}

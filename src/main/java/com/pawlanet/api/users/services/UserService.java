package com.pawlanet.api.users.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.pawlanet.api.users.dto.request.CreateUserRequest;
import com.pawlanet.api.users.dto.response.UserResponse;

import lombok.extern.slf4j.Slf4j;

@Service
public interface UserService {

	public UserResponse createUser(CreateUserRequest request);
	public UserResponse getUserById(Long id);
	public List<UserResponse> getAllUsers();
}

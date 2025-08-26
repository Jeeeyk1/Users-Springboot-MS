package com.pawlanet.api.users.services.impl;

import java.util.List;
import java.util.Map;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import com.pawlanet.api.users.dto.request.CreateUserRequest;
import com.pawlanet.api.users.dto.response.ApiResponse;
import com.pawlanet.api.users.dto.response.UserResponse;
import com.pawlanet.api.users.entity.UserEntity;
import com.pawlanet.api.users.entity.UserEntity.UserStatus;
import com.pawlanet.api.users.enums.ErrorCodes;
import com.pawlanet.api.users.eventlistner.NewUserEvent;
import com.pawlanet.api.users.exception.BusinessException;
import com.pawlanet.api.users.repository.UserRepository;
import com.pawlanet.api.users.services.UserService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class IUserService implements UserService {

	private final UserRepository repository;
	private final ApplicationEventPublisher eventPublisher;

	public IUserService(UserRepository repository, ApplicationEventPublisher eventPublisher) {
		this.repository = repository;
		this.eventPublisher = eventPublisher;

	}

	@Override
	public UserResponse createUser(CreateUserRequest request) {
		// TODO Auto-generated method stub

		log.info("Creating user for {}", request.getEmail());

		if (repository.existsByEmail(request.getEmail())) {
			log.warn("Acount {} already exist.", request.getEmail());
			throw new BusinessException(ErrorCodes.USER_EMAIL_ALREADY_EXISTS);
		}
		new UserEntity();
		UserEntity newUser = UserEntity.builder().firstName(request.getFirstName()).lastName(request.getLastName())
				.email(request.getEmail()).phone(request.getPhone()).build();

		newUser.setStatus(UserStatus.ACTIVE);

		UserEntity savedUser = repository.save(newUser);
		eventPublisher.publishEvent( new NewUserEvent( savedUser.getId()));
		log.info("User {} successfully created!", savedUser.getEmail());
		return UserResponse.builder().createdAt(savedUser.getCreatedAt()).email(savedUser.getEmail())
				.firstName(savedUser.getFirstName()).lastName(savedUser.getLastName()).id(savedUser.getId())
				.phone(savedUser.getPhone()).status(savedUser.getStatus()).build();
	}

	@Override
	public UserResponse getUserById(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<UserResponse> getAllUsers() {
		// TODO Auto-generated method stub
		log.info("Getting all users.");
		
		List<UserEntity> allUsers = repository.findAll();
		log.info("{} users found",allUsers.size());
		List<UserResponse> response = allUsers.stream().map(user -> new UserResponse(user.getId(),user.getFirstName(),user.getLastName(),user.getEmail(),user.getPhone(),user.getStatus(),user.getCreatedAt(),user.getUpdatedAt(),user.getLastLoginAt())).toList();
		return response;
	}

}

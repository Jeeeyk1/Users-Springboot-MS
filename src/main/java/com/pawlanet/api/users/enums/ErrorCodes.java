package com.pawlanet.api.users.enums;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ErrorCodes {

	USER_NOT_FOUND("User not found", HttpStatus.NOT_FOUND),
	USER_EMAIL_ALREADY_EXISTS("Email already exists", HttpStatus.CONFLICT),
	INVALID_INPUT("Invalid input provided", HttpStatus.BAD_REQUEST),
	UNAUTHORIZED("Unauthorized access", HttpStatus.UNAUTHORIZED), FORBIDDEN("Access forbidden", HttpStatus.FORBIDDEN),
	INTERNAL_ERROR("Internal server error", HttpStatus.INTERNAL_SERVER_ERROR);

	private final String message;
	private final HttpStatus httpStatus;
}
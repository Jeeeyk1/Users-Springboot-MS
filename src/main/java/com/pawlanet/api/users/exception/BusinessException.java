package com.pawlanet.api.users.exception;

import com.pawlanet.api.users.enums.ErrorCodes;

public class BusinessException extends RuntimeException {

	private final ErrorCodes errCode;

	public BusinessException(ErrorCodes errorCode) {
		super(errorCode.getMessage());
		this.errCode = errorCode;
	}

}

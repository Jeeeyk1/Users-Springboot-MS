package com.pawlanet.api.users.dto.request;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateUserRequest {

	@Size(min = 2, max = 100, message = "First name must be between 2 and 100 characters")
	private String firstName;

	@Size(min = 2, max = 100, message = "Last name must be between 2 and 100 characters")
	private String lastName;

	@Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Invalid phone number format")
	private String phone;

	@Pattern(regexp = "ACTIVE|INACTIVE|SUSPENDED", message = "Status must be ACTIVE, INACTIVE, or SUSPENDED")
	private String status;
}
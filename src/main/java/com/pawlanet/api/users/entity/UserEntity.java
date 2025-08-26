package com.pawlanet.api.users.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.persistence.Index;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "users", indexes = { @Index(name = "idx_user_email", columnList = "email"),
		@Index(name = "idx_user_status", columnList = "status") })
@Data
@Builder
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class UserEntity extends BaseEntity {



	public UserEntity() {
		// TODO Auto-generated constructor stub
	}

	@Column(name = "first_name", nullable = false, length = 100)
	@NotBlank(message = "First name is required")
	private String firstName;

	@Column(name = "last_name", nullable = false, length = 100)
	@NotBlank(message = "Last name is required")
	private String lastName;

	@Column(name = "email", nullable = false, unique = true, length = 255)
	@Email(message = "Invalid email format")
	@NotBlank(message = "Email is required")
	private String email;

	@Column(name = "phone", length = 20)
	@Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Invalid phone number")
	private String phone;

	@Enumerated(EnumType.STRING)
	@Column(name = "status", nullable = false)
	private UserStatus status = UserStatus.ACTIVE;

	@Column(name = "last_login_at")
	private LocalDateTime lastLoginAt;

	public enum UserStatus {
		ACTIVE, INACTIVE, SUSPENDED, PENDING
	}
}

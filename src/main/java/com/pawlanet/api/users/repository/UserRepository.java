package com.pawlanet.api.users.repository;

import java.awt.print.Pageable;
import java.util.Optional;

import org.springframework.data.domain.Page;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pawlanet.api.users.entity.UserEntity;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Integer> {

//	@Query("SELECT u FROM User u WHERE u.status = :status AND u.isDeleted = false")
//	Page<UserEntity> findByStatus(@Param("status") UserEntity.UserStatus status, Pageable pageable);

//	@Modifying
//	@Query("UPDATE User u SET u.isDeleted = true WHERE u.id = :id")
//	void softDeleteById(@Param("id") Long id);

	boolean existsByEmail(String email);

	Optional<UserEntity> findByEmail(String email);
}

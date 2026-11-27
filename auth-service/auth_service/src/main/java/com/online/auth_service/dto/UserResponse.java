package com.online.auth_service.dto;

import com.online.auth_service.model.Role;

<<<<<<< HEAD
public record UserResponse(Long id, String fullName, String email, Role role) {
=======
public record UserResponse(
		Long id, 
		String fullName, 
		String email, 
		Role role) {
>>>>>>> 9d923f525467e317f0f6143b7203d3c147fac9a0
}
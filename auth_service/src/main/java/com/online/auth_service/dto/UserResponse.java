package com.online.auth_service.dto;

import com.online.auth_service.model.Role;

public record UserResponse(
		Long id, 
		String fullName, 
		String email, 
		Role role) {
}
package com.online.auth_service.dto;

public record LoginResponse(
		String accessToken, 
		String tokenType, 
		long expiresInSeconds
	) {
}

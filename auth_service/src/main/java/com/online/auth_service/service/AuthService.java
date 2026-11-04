package com.online.auth_service.service;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.online.auth_service.dto.RegisterRequest;
import com.online.auth_service.dto.UserResponse;
import com.online.auth_service.exception.EmailAlreadyExistsException;
import com.online.auth_service.model.Role;
import com.online.auth_service.model.User;
import com.online.auth_service.repository.UserRepository;

@Service
public class AuthService {

	private static final Logger logger = LoggerFactory.getLogger(AuthService.class);

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	public UserResponse register(RegisterRequest request) {
		String email = request.email().trim().toLowerCase();
		if (userRepository.existsByEmail(email)) {
			throw new EmailAlreadyExistsException();
		}

		User user = new User();
		user.setFullName(request.fullName().trim());
		user.setEmail(email);
		user.setPasswordHash(passwordEncoder.encode(request.password()));
		user.setRole(Role.USER);

		User saved = userRepository.save(user);
		logger.info("User registered with id {}", saved.getId());
		return new UserResponse(saved.getId(), saved.getFullName(), saved.getEmail(), saved.getRole());
	}
}
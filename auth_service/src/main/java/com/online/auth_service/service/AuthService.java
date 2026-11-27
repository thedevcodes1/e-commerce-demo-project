package com.online.auth_service.service;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.online.auth_service.dto.LoginRequest;
import com.online.auth_service.dto.LoginResponse;
import com.online.auth_service.dto.RegisterRequest;
import com.online.auth_service.dto.UserResponse;
import com.online.auth_service.exception.EmailAlreadyExistsException;
import com.online.auth_service.exception.InvalidCredentialsException;
import com.online.auth_service.model.Role;
import com.online.auth_service.model.User;
import com.online.auth_service.repository.UserRepository;

@Service
public class AuthService {

	private static final Logger logger = LoggerFactory.getLogger(AuthService.class);

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtService jwtService;

	public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService)  {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtService = jwtService;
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
	
	public LoginResponse login(LoginRequest request) {
        String email = request.email().trim().toLowerCase();
        User user = userRepository.findByEmail(email)
                .orElseThrow(InvalidCredentialsException::new);

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
           logger.warn("Failed login attempt for user id {}", user.getId());
            throw new InvalidCredentialsException();
        }

        String token = jwtService.generateToken(user);
        logger.info("User logged in with id {}", user.getId());
        return new LoginResponse(token, "Bearer", jwtService.getExpirationSeconds());
    }
}
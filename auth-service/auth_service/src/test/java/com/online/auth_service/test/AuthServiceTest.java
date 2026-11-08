package com.online.auth_service.test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.online.auth_service.dto.RegisterRequest;
import com.online.auth_service.dto.UserResponse;
import com.online.auth_service.exception.EmailAlreadyExistsException;
import com.online.auth_service.model.Role;
import com.online.auth_service.model.User;
import com.online.auth_service.repository.UserRepository;
import com.online.auth_service.service.AuthService;

@ExtendWith(MockitoExtension.class)
public class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AuthService authService;

    @Test
    void register_savesUserWithHashedPasswordAndUserRole() {
        RegisterRequest request =
                new RegisterRequest("Test User", "test@example.com", "Secret123");
        when(userRepository.existsByEmail("test@example.com")).thenReturn(false);
        when(passwordEncoder.encode("Secret123")).thenReturn("hashed-secret");
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> {
            User saved = invocation.getArgument(0);
            saved.setId(1L);
            return saved;
        });

        UserResponse result = authService.register(request);

        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(captor.capture());
        User saved = captor.getValue();
        assertThat(saved.getPasswordHash()).isEqualTo("hashed-secret");
        assertThat(saved.getPasswordHash()).isNotEqualTo("Secret123");
        assertThat(saved.getRole()).isEqualTo(Role.USER);
        assertThat(result.id()).isEqualTo(1L);
        assertThat(result.email()).isEqualTo("test@example.com");
    }

    @Test
    void register_trimsAndLowercasesEmail() {
        RegisterRequest request =
                new RegisterRequest("Test User", "  TEST@Example.COM ", "Secret123");
        when(userRepository.existsByEmail("test@example.com")).thenReturn(false);
        when(passwordEncoder.encode(anyString())).thenReturn("hashed");
        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        UserResponse result = authService.register(request);

        assertThat(result.email()).isEqualTo("test@example.com");
    }  

    @Test
    void register_throwsException_whenEmailAlreadyExists() {
        RegisterRequest request =
                new RegisterRequest("Test User", "test@example.com", "Secret123");
        when(userRepository.existsByEmail("test@example.com")).thenReturn(true);

        assertThatThrownBy(() -> authService.register(request))
                .isInstanceOf(EmailAlreadyExistsException.class)
                .hasMessage("Email is already registered");

        verify(userRepository, never()).save(any(User.class));
        verify(passwordEncoder, never()).encode(anyString());
    }

    @Test
    void bcrypt_givesDifferentHashesButBothMatch() {
        PasswordEncoder encoder = new BCryptPasswordEncoder();

        String first = encoder.encode("Secret123");
        String second = encoder.encode("Secret123");

        assertThat(first).isNotEqualTo(second);
        assertThat(encoder.matches("Secret123", first)).isTrue();
        assertThat(encoder.matches("Secret123", second)).isTrue();
        assertThat(encoder.matches("wrong-password", first)).isFalse();
    }
}

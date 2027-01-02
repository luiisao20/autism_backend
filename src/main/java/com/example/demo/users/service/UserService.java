package com.example.demo.users.service;

import com.example.demo.common.ApiException;
import com.example.demo.common.PageResponse;
import com.example.demo.security.JwtService;
import com.example.demo.users.dto.AuthUserResponse;
import com.example.demo.users.dto.CreateUserRequest;
import com.example.demo.users.dto.LoginRequest;
import com.example.demo.users.dto.UpdateUserRequest;
import com.example.demo.users.dto.UserResponse;
import com.example.demo.users.entity.UserEntity;
import com.example.demo.users.entity.UserStatus;
import com.example.demo.users.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public record AuthSessionResult(String token, AuthUserResponse user) {}

    public AuthSessionResult login(LoginRequest request) {
        String normalizedEmail = request.email().trim().toLowerCase();
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(normalizedEmail, request.password())
        );

        UserEntity user = userRepository.findByEmailIgnoreCase(normalizedEmail)
                .orElseThrow(() -> ApiException.unauthorized("Credenciales inválidas"));

        if (user.getStatus() != UserStatus.ENABLED) {
            throw ApiException.forbidden("Usuario deshabilitado");
        }

        String token = jwtService.generateToken(user.getUuid(), user.getRole().name());
        return new AuthSessionResult(token, AuthUserResponse.from(user));
    }

    @Transactional(readOnly = true)
    public AuthUserResponse getPublicProfile(UUID uuid) {
        return AuthUserResponse.from(findEntity(uuid));
    }

    @Transactional
    public UserResponse createUser(CreateUserRequest request) {
        String normalizedEmail = request.email().trim().toLowerCase();
        if (userRepository.existsByEmailIgnoreCase(normalizedEmail)) {
            throw ApiException.conflict("Ya existe un usuario con el correo: " + normalizedEmail);
        }

        UserEntity entity = UserEntity.builder()
                .name(request.name().trim())
                .lastName(request.lastName().trim())
                .email(normalizedEmail)
                .password(passwordEncoder.encode(request.password()))
                .role(request.role())
                .status(request.status() != null ? request.status() : UserStatus.ENABLED)
                .build();

        return UserResponse.from(userRepository.save(entity));
    }

    @Transactional(readOnly = true)
    public PageResponse<UserResponse> listUsers(int page, int size) {
        Sort sort = Sort.by(
                Sort.Order.asc("lastName").ignoreCase(),
                Sort.Order.asc("name").ignoreCase()
        );
        Pageable pageable = PageResponse.toPageable(page, size, sort);
        return PageResponse.from(userRepository.findAll(pageable), UserResponse::from);
    }

    @Transactional(readOnly = true)
    public UserResponse getUser(UUID uuid) {
        return UserResponse.from(findEntity(uuid));
    }

    @Transactional
    public UserResponse updateUser(UUID uuid, UpdateUserRequest request) {
        UserEntity user = findEntity(uuid);

        if (request.name() != null && !request.name().isBlank()) {
            user.setName(request.name().trim());
        }
        if (request.lastName() != null && !request.lastName().isBlank()) {
            user.setLastName(request.lastName().trim());
        }
        if (request.email() != null && !request.email().isBlank()) {
            String normalizedEmail = request.email().trim().toLowerCase();
            if (!normalizedEmail.equalsIgnoreCase(user.getEmail())
                    && userRepository.existsByEmailIgnoreCase(normalizedEmail)) {
                throw ApiException.conflict("Ya existe un usuario con el correo: " + normalizedEmail);
            }
            user.setEmail(normalizedEmail);
        }
        if (request.password() != null && !request.password().isBlank()) {
            user.setPassword(passwordEncoder.encode(request.password()));
        }
        if (request.role() != null) {
            user.setRole(request.role());
        }
        if (request.status() != null) {
            user.setStatus(request.status());
        }

        return UserResponse.from(userRepository.save(user));
    }

    @Transactional
    public UserResponse updateStatus(UUID uuid, UserStatus status) {
        UserEntity user = findEntity(uuid);
        user.setStatus(status);
        return UserResponse.from(userRepository.save(user));
    }

    private UserEntity findEntity(UUID uuid) {
        return userRepository.findById(uuid)
                .orElseThrow(() -> ApiException.notFound("Usuario no encontrado: " + uuid));
    }
}

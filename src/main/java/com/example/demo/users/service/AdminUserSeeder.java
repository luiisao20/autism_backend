package com.example.demo.users.service;

import com.example.demo.users.entity.UserEntity;
import com.example.demo.users.entity.UserRole;
import com.example.demo.users.entity.UserStatus;
import com.example.demo.users.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@Order(1)
@RequiredArgsConstructor
public class AdminUserSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.seed.admin.name}")
    private String adminName;

    @Value("${app.seed.admin.last-name}")
    private String adminLastName;

    @Value("${app.seed.admin.email}")
    private String adminEmail;

    @Value("${app.seed.admin.password:}")
    private String adminPassword;

    @Override
    public void run(String... args) {
        String normalizedEmail = adminEmail.trim().toLowerCase();
        if (userRepository.existsByEmailIgnoreCase(normalizedEmail)) {
            log.info("Admin seed ya existe: {}", normalizedEmail);
            return;
        }

        if (adminPassword == null || adminPassword.isBlank()) {
            log.warn("ADMIN_SEED_PASSWORD no está configurada; se omite la creación del usuario administrador inicial.");
            return;
        }

        UserEntity admin = UserEntity.builder()
                .name(adminName.trim())
                .lastName(adminLastName.trim())
                .email(normalizedEmail)
                .password(passwordEncoder.encode(adminPassword))
                .role(UserRole.ADMIN)
                .status(UserStatus.ENABLED)
                .build();

        userRepository.save(admin);
        log.info("Usuario administrador inicial creado: {} ({})", admin.getEmail(), admin.getUuid());
    }
}

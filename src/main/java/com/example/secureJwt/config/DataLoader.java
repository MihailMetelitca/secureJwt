package com.example.secureJwt.config;

import com.example.secureJwt.model.Role;
import com.example.secureJwt.model.User;
import com.example.secureJwt.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {


    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        if (userRepository.count() == 0) {
            // Создание пользователей с разными ролями
            User user = new User();
            user.setUsername("user");
            user.setPassword(passwordEncoder.encode("user123"));
            user.setRole(Role.USER);
            user.setAccountNonLocked(true);
            user.setFailedAttempts(0);
            userRepository.save(user);

            User moderator = new User();
            moderator.setUsername("moderator");
            moderator.setPassword(passwordEncoder.encode("mod123"));
            moderator.setRole(Role.MODERATOR);
            moderator.setAccountNonLocked(true);
            moderator.setFailedAttempts(0);
            userRepository.save(moderator);

            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(Role.SUPER_ADMIN);
            admin.setAccountNonLocked(true);
            admin.setFailedAttempts(0);
            userRepository.save(admin);

            System.out.println("Test users created:");
            System.out.println("User: user/user123 (ROLE_USER)");
            System.out.println("Moderator: moderator/mod123 (ROLE_MODERATOR)");
            System.out.println("Admin: admin/admin123 (ROLE_SUPER_ADMIN)");
        }
    }
}

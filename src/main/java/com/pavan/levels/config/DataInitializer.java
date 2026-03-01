package com.pavan.levels.config;

import com.pavan.levels.entity.Role;
import com.pavan.levels.entity.User;
import com.pavan.levels.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        if (!userRepository.existsByUserName("admin")) {

            User admin = User.builder()
                    .userName("admin")
                    .password(passwordEncoder.encode("123"))
                    .role(Role.ADMIN)
                    .build();

            userRepository.save(admin);
        }

        if (!userRepository.existsByUserName("pavan")) {

            User user = User.builder()
                    .userName("pavan")
                    .password(passwordEncoder.encode("123"))
                    .role(Role.USER)
                    .build();

            userRepository.save(user);
        }

        System.out.println("Default users created successfully!");
    }
}
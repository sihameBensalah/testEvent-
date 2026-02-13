package org.example.testevn.Config;

import org.example.testevn.Repository.UserRepository;
import org.example.testevn.model.Role;
import org.example.testevn.model.User;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        createUserIfNotExists(
                "Admin",
                "admin@mail.com",
                "123456",
                Role.ADMIN
        );




    }

    private void createUserIfNotExists(String name, String email, String rawPassword, Role role) {
        if (userRepository.existsByEmail(email)) return;

        User u = new User();
        u.setName(name);
        u.setEmail(email);
        u.setPassword(passwordEncoder.encode(rawPassword));
        u.setRole(role);

        userRepository.save(u);

        System.out.println("✅ Created default user: " + email + " (" + role + ")");
    }
}

package com.blog.apis.config;

import java.util.Set;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.blog.apis.entity.Role;
import com.blog.apis.entity.User;
import com.blog.apis.exception.ResourceNotFoundException;
import com.blog.apis.repository.RoleRepository;
import com.blog.apis.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class AdminUserSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // 👇 Prevent duplicate creation
        if (userRepository.findByEmail("cj@gmail.com").isEmpty()) {

            User user = new User();
            user.setEmail("cj@gmail.com");
            user.setAbout("I am admin");
            user.setName("Admin");
            user.setPassword(passwordEncoder.encode("12345678"));

            // 👇 Throws 404 if ROLE_ADMIN doesn't exist
            Role role = roleRepository.findByName("ROLE_ADMIN")
                    .orElseThrow(() -> new ResourceNotFoundException("Role", "name", "ROLE_ADMIN"));

            user.setRoles(Set.of(role));
            userRepository.save(user);

            System.out.println("✅ Admin user created: cj@gmail.com / 12345678");
        } else {
            System.out.println("✅ Admin user already exists");
        }
    }
}

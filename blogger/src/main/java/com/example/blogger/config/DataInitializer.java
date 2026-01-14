package com.example.blogger.config;

import com.example.blogger.model.Role;
import com.example.blogger.model.User;
import com.example.blogger.repository.RoleRepository;
import com.example.blogger.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;
import java.util.Set;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner init(
            RoleRepository roleRepo,
            UserRepository userRepo,
            PasswordEncoder encoder) {

        return args -> {
            // Create roles if they do not exist
            Role adminRole = createRoleIfNotExists(roleRepo, "ROLE_ADMIN");
            Role authorRole = createRoleIfNotExists(roleRepo, "ROLE_AUTHOR");
            Role userRole = createRoleIfNotExists(roleRepo, "ROLE_USER");

            // Create admin user if not exists
            if (userRepo.findByUsername("admin").isEmpty()) {
                User adminUser = new User();
                adminUser.setUsername("admin");
                adminUser.setPassword(encoder.encode("admin123"));
                adminUser.setRoles(Set.of(adminRole, authorRole));
                userRepo.save(adminUser);
                System.out.println("✅ Default admin user created: username=admin, password=admin123");
            } else {
                System.out.println("ℹ️ Admin user already exists. Skipping creation.");
            }
        };
    }

    private Role createRoleIfNotExists(RoleRepository roleRepo, String roleName) {
        Optional<Role> existingRole = roleRepo.findByName(roleName);
        return existingRole.orElseGet(() -> {
            Role newRole = new Role();
            newRole.setName(roleName);
            return roleRepo.save(newRole);
        });
    }
}

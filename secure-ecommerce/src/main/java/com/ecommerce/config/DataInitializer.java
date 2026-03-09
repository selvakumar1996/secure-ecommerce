package com.ecommerce.config;

import com.ecommerce.model.entity.Role;
import com.ecommerce.model.entity.User;
import com.ecommerce.model.enums.UserStatus;
import com.ecommerce.repository.UserRepository;
import com.ecommerce.repository.RoleRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository,
                           RoleRepository roleRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostConstruct
    public void init() {

        if (userRepository.count() == 0) {

            // create role
            Role role = new Role();
            role.setName("ADMIN");

            // save role first
            role = roleRepository.save(role);

            // create user
            User user = new User();
            user.setUsername("admin");
            user.setPassword(passwordEncoder.encode("1234"));
            user.setStatus(UserStatus.ACTIVE);
            user.setRole(role);

            // save user
            userRepository.save(user);
        }
    }
}
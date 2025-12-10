package com.example.bookapi.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.bookapi.model.User;
import com.example.bookapi.repository.UserRepository;

import jakarta.annotation.PostConstruct;

@Service
public class UserService {

    private final UserRepository repo;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository repo, PasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
    }

    public User findByUsername(String username) {
        return repo.findByUsername(username).orElse(null);
    }

    // Bootstrap a default user for testing
    @PostConstruct
    public void initDefaultUser() {
        if (repo.findByUsername("user").isEmpty()) {
            User u = new User();
            u.setUsername("user");
            u.setPassword(passwordEncoder.encode("password")); // password = "password"
            repo.save(u);
        }
    }
}

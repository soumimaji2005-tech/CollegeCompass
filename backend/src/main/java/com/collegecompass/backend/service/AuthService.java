package com.collegecompass.backend.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.collegecompass.backend.dto.RegisterRequest;
import com.collegecompass.backend.dto.UserResponse;
import com.collegecompass.backend.entity.User;
import com.collegecompass.backend.exception.DuplicateResourceException;
import com.collegecompass.backend.repository.UserRepository;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse register(RegisterRequest req) {
        if (userRepository.existsByEmail(req.getEmail())) {
            throw new DuplicateResourceException("Email is already registered");
        }

        User user = new User();
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole("STUDENT");
        user.setVerified(false);
        User saved = userRepository.save(user);

        UserResponse res = new UserResponse();
        res.setId(saved.getId());
        res.setName(saved.getName());
        res.setEmail(saved.getEmail());
        res.setRole(saved.getRole());
        res.setVerified(saved.isVerified());
        return res;
    }
}
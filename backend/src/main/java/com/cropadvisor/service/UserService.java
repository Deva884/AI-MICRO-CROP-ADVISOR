package com.cropadvisor.service;

import com.cropadvisor.dto.AuthResponse;
import com.cropadvisor.dto.LoginRequest;
import com.cropadvisor.dto.RegisterRequest;
import com.cropadvisor.entity.User;
import com.cropadvisor.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public AuthResponse registerUser(RegisterRequest request) {
        Optional<User> existingUser = userRepository.findByEmail(request.getEmail());
        if (existingUser.isPresent()) {
            return new AuthResponse("Email already registered", null, null, null, null);
        }

        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        // For a simple student project, we store plain text or simple hash. 
        // In real apps, use BCryptPasswordEncoder.
        user.setPassword(request.getPassword());
        
        userRepository.save(user);

        return new AuthResponse("Registration successful", user.getId(), user.getFullName(), user.getEmail(), user.getRole());
    }

    public AuthResponse loginUser(LoginRequest request) {
        Optional<User> userOptional = userRepository.findByEmail(request.getEmail());
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            if (user.getPassword().equals(request.getPassword())) {
                return new AuthResponse("Login successful", user.getId(), user.getFullName(), user.getEmail(), user.getRole());
            }
        }
        return new AuthResponse("Invalid email or password", null, null, null, null);
    }
}

package com.rahul.jira.service;

import com.rahul.jira.entity.User;
import com.rahul.jira.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    /**
     * 1. Register a new User
     * Check if email is taken, then save.
     */
    public User registerUser(User user) {
        // Step 1: Check if email already exists
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email is already in use: " + user.getEmail());
        }

        // Step 2: (Security Note) In a real production app, hash the password here!
        // e.g., user.setPassword(passwordEncoder.encode(user.getPassword()));
        // For this learning project, we are storing it as plain text.

        return userRepository.save(user);
    }

    /**
     * 2. Login Logic
     * Find user by email, check if password matches.
     */
    public User loginUser(String email, String password) {
        // Step 1: Find user
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        // Step 2: Check password
        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid email or password");
        }

        return user;
    }

    /**
     * 3. Helper: Get User by ID
     * Used by ProjectService and IssueService to link items to users.
     */
    public User getUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));
    }
}
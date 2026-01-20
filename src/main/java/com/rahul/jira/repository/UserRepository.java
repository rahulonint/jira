package com.rahul.jira.repository;

import com.rahul.jira.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // 1. Find User by Email (Authentication)
    // Used during Login to load the user and check their password
    // Returns Optional because the user might not exist
    Optional<User> findByEmail(String email);

    // 2. Check if Email Exists (Registration)
    // Used during Sign Up to prevent duplicate accounts
    boolean existsByEmail(String email);
}
package com.rahul.jira.repository;

import com.rahul.jira.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {

    // Fetch all comments for a specific Issue (Ticket)
    // This will return them in the order they were created (by ID usually)
    List<Comment> findByIssueId(Long issueId);

    // Optional: Find all comments made by a specific user (for Activity Log)
    List<Comment> findByUserId(Long userId);
}
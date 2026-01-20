package com.rahul.jira.service;

import com.rahul.jira.entity.Comment;
import com.rahul.jira.entity.Issue;
import com.rahul.jira.entity.User;
import com.rahul.jira.repository.CommentRepository;
import com.rahul.jira.repository.IssueRepository;
import com.rahul.jira.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private IssueRepository issueRepository;

    @Autowired
    private UserRepository userRepository;

    /**
     * 1. Add a Comment to an Issue
     */
    public Comment addComment(Long issueId, Long userId, String content) {
        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Comment comment = Comment.builder().issue(issue).user(user).content(content).build();

        // Date is handled automatically by @CreationTimestamp in Entity

        return commentRepository.save(comment);
    }

    /**
     * 2. Get All Comments for an Issue (Ordered by Date usually)
     */
    public List<Comment> getCommentsByIssue(Long issueId) {
        return commentRepository.findByIssueId(issueId);
    }
}
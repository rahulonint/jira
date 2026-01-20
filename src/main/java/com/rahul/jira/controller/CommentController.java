package com.rahul.jira.controller;

import com.rahul.jira.entity.Comment;
import com.rahul.jira.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/comments")
@CrossOrigin(origins = "*")
public class CommentController {

    @Autowired
    private CommentService commentService;

    // 1. Add Comment
    // POST http://localhost:8080/api/comments?issueId=1&userId=2
    @PostMapping
    public ResponseEntity<?> addComment(@RequestParam Long issueId,
                                        @RequestParam Long userId,
                                        @RequestBody Map<String, String> payload) {
        try {
            String content = payload.get("content");
            Comment comment = commentService.addComment(issueId, userId, content);
            return ResponseEntity.ok(comment);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 2. Get Comments for an Issue
    // GET http://localhost:8080/api/comments/issue/1
    @GetMapping("/issue/{issueId}")
    public List<Comment> getComments(@PathVariable Long issueId) {
        return commentService.getCommentsByIssue(issueId);
    }
}
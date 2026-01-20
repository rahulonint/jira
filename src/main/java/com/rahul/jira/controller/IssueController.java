package com.rahul.jira.controller;

import com.rahul.jira.entity.Issue;
import com.rahul.jira.entity.enums.IssueStatus;
import com.rahul.jira.service.IssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/issues")
@CrossOrigin(origins = "*")
public class IssueController {

    @Autowired
    private IssueService issueService;

    // 1. Create Issue (Story/Bug)
    // POST http://localhost:8080/api/issues?projectId=1&reporterId=2
    @PostMapping
    public ResponseEntity<?> createIssue(@RequestBody Issue issue,
                                         @RequestParam Long projectId,
                                         @RequestParam Long reporterId) {
        try {
            Issue createdIssue = issueService.createIssue(issue, projectId, reporterId);
            return ResponseEntity.ok(createdIssue);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 2. Create Subtask
    // POST http://localhost:8080/api/issues/2/subtasks
    // Creates a subtask under Issue #2
    @PostMapping("/{parentId}/subtasks")
    public ResponseEntity<?> createSubtask(@PathVariable Long parentId, @RequestBody Issue subtask) {
        try {
            Issue createdSubtask = issueService.createSubtask(parentId, subtask);
            return ResponseEntity.ok(createdSubtask);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 3. Update Status (Drag and Drop on Board)
    // PUT http://localhost:8080/api/issues/5/status?status=IN_PROGRESS
    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestParam IssueStatus status) {
        try {
            Issue updatedIssue = issueService.updateStatus(id, status);
            return ResponseEntity.ok(updatedIssue);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 4. Assign Issue to User
    // PUT http://localhost:8080/api/issues/5/assignee/3
    @PutMapping("/{id}/assignee/{userId}")
    public ResponseEntity<?> assignIssue(@PathVariable Long id, @PathVariable Long userId) {
        try {
            Issue updatedIssue = issueService.assignIssue(id, userId);
            return ResponseEntity.ok(updatedIssue);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 5. Move Issue to Sprint (Planning)
    // PUT http://localhost:8080/api/issues/5/sprint/2
    @PutMapping("/{id}/sprint/{sprintId}")
    public ResponseEntity<?> addToSprint(@PathVariable Long id, @PathVariable Long sprintId) {
        try {
            Issue updatedIssue = issueService.addToSprint(id, sprintId);
            return ResponseEntity.ok(updatedIssue);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 6. Get Board Issues (Active Sprint)
    // GET http://localhost:8080/api/issues/sprint/2
    @GetMapping("/sprint/{sprintId}")
    public List<Issue> getIssuesBySprint(@PathVariable Long sprintId) {
        return issueService.getIssuesBySprint(sprintId);
    }

    // 7. Get Backlog Issues (No Sprint)
    // GET http://localhost:8080/api/issues/backlog/1 (1 = Project ID)
    @GetMapping("/backlog/{projectId}")
    public List<Issue> getBacklogIssues(@PathVariable Long projectId) {
        return issueService.getBacklogIssues(projectId);
    }
}
package com.rahul.jira.entity.enums;

public enum IssueStatus {
    TODO,           // In the backlog/board, not started
    IN_PROGRESS,    // Developer is working on it
    IN_REVIEW,      // (Optional) Pull Request sent, waiting for review
    DONE            // Completed and Merged
}
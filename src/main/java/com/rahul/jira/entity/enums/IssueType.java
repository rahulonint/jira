package com.rahul.jira.entity.enums;

public enum IssueType {
    EPIC,       // A large body of work that can be broken down
    STORY,      // A feature from the user's perspective
    TASK,       // A technical task (e.g., "Upgrade Database")
    BUG,        // A problem to be fixed
    SUBTASK     // A small piece of work that is part of a Story/Task
}
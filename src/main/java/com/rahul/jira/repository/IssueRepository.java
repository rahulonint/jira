package com.rahul.jira.repository;

import com.rahul.jira.entity.Issue;
import com.rahul.jira.entity.enums.IssueStatus;
import com.rahul.jira.entity.enums.IssueType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IssueRepository extends JpaRepository<Issue, Long> {

    // 1. Basic Filters
    // Fetch all issues for a specific project
    List<Issue> findByProjectId(Long projectId);

    // Fetch all issues in a specific Sprint (Active board view)
    List<Issue> findBySprintId(Long sprintId);

    // Fetch issues assigned to a specific user (My Tasks)
    List<Issue> findByAssigneeId(Long assigneeId);

    // Fetch issues reported by a user (Created by Me)
    List<Issue> findByReporterId(Long reporterId);

    // 2. Backlog Logic
    // Fetch issues that belong to a project but are NOT in any sprint (The Backlog)
    List<Issue> findByProjectIdAndSprintIsNull(Long projectId);

    // 3. Subtask Logic
    // Fetch all subtasks for a specific parent issue (e.g., all tasks for User Story #101)
    List<Issue> findByParentId(Long parentId);

    // Fetch only top-level issues (Stories/Bugs) excluding subtasks
    // Useful for the main board view so you don't clutter it with tiny subtasks
    List<Issue> findByProjectIdAndParentIsNull(Long projectId);

    // 4. Advanced/Status Filters
    // Fetch all DONE tickets in a sprint (for reports)
    List<Issue> findBySprintIdAndStatus(Long sprintId, IssueStatus status);
}
package com.rahul.jira.service;

import com.rahul.jira.entity.Issue;
import com.rahul.jira.entity.Project;
import com.rahul.jira.entity.Sprint;
import com.rahul.jira.entity.User;
import com.rahul.jira.entity.enums.IssueStatus;
import com.rahul.jira.repository.IssueRepository;
import com.rahul.jira.repository.ProjectRepository;
import com.rahul.jira.repository.SprintRepository;
import com.rahul.jira.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IssueService {

    @Autowired
    private IssueRepository issueRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SprintRepository sprintRepository;

    /**
     * 1. Create a new Issue (Story/Bug)
     */
    public Issue createIssue(Issue issue, Long projectId, Long reporterId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        User reporter = userRepository.findById(reporterId)
                .orElseThrow(() -> new RuntimeException("Reporter not found"));

        issue.setProject(project);
        issue.setReporter(reporter);
        issue.setStatus(IssueStatus.TODO); // Default status

        // By default, issues go to Backlog (sprint is null), so we don't set it here unless specified.

        return issueRepository.save(issue);
    }

    /**
     * 2. Create a Subtask
     * Links a new issue to a parent issue.
     */
    public Issue createSubtask(Long parentId, Issue subtask) {
        Issue parent = issueRepository.findById(parentId)
                .orElseThrow(() -> new RuntimeException("Parent issue not found"));

        subtask.setParent(parent);
        subtask.setProject(parent.getProject()); // Inherit Project
        subtask.setSprint(parent.getSprint());   // Inherit Sprint
        subtask.setReporter(parent.getReporter()); // Or current user

        return issueRepository.save(subtask);
    }

    /**
     * 3. Update Status (Drag & Drop)
     * e.g., Moving card from TODO to IN_PROGRESS
     */
    public Issue updateStatus(Long issueId, IssueStatus newStatus) {
        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue not found"));

        issue.setStatus(newStatus);
        return issueRepository.save(issue);
    }

    /**
     * 4. Assign Issue to a User
     */
    public Issue assignIssue(Long issueId, Long assigneeId) {
        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue not found"));

        User assignee = userRepository.findById(assigneeId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        issue.setAssignee(assignee);
        return issueRepository.save(issue);
    }

    /**
     * 5. Add Issue to a Sprint
     * Moving an item from Backlog -> Sprint 1
     */
    public Issue addToSprint(Long issueId, Long sprintId) {
        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue not found"));

        Sprint sprint = sprintRepository.findById(sprintId)
                .orElseThrow(() -> new RuntimeException("Sprint not found"));

        issue.setSprint(sprint);
        return issueRepository.save(issue);
    }

    /**
     * 6. Get Issues for Board (Active Sprint)
     */
    public List<Issue> getIssuesBySprint(Long sprintId) {
        return issueRepository.findBySprintId(sprintId);
    }

    /**
     * 7. Get Backlog Issues (No Sprint Assigned)
     */
    public List<Issue> getBacklogIssues(Long projectId) {
        return issueRepository.findByProjectIdAndSprintIsNull(projectId);
    }
}
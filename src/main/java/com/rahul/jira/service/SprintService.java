package com.rahul.jira.service;

import com.rahul.jira.entity.Issue;
import com.rahul.jira.entity.Project;
import com.rahul.jira.entity.Sprint;
import com.rahul.jira.entity.enums.IssueStatus;
import com.rahul.jira.entity.enums.SprintStatus;
import com.rahul.jira.repository.IssueRepository;
import com.rahul.jira.repository.ProjectRepository;
import com.rahul.jira.repository.SprintRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class SprintService {

    @Autowired
    private SprintRepository sprintRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private IssueRepository issueRepository;

    /**
     * 1. Create a Sprint
     * Usually created in "PLANNED" status.
     */
    public Sprint createSprint(Sprint sprint, Long projectId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        sprint.setProject(project);
        sprint.setStatus(SprintStatus.PLANNED); // Default status
        return sprintRepository.save(sprint);
    }

    /**
     * 2. Start a Sprint
     * Logic: Ensure no other sprint is currently ACTIVE for this project.
     */
    public Sprint startSprint(Long sprintId, LocalDateTime startDate, LocalDateTime endDate) {
        Sprint sprint = sprintRepository.findById(sprintId)
                .orElseThrow(() -> new RuntimeException("Sprint not found"));

        // Check if there is already an active sprint
        Optional<Sprint> activeSprint = sprintRepository.findByProjectIdAndStatus(
                sprint.getProject().getId(), SprintStatus.ACTIVE);

        if (activeSprint.isPresent()) {
            throw new RuntimeException("Cannot start sprint. Project already has an active sprint: "
                    + activeSprint.get().getName());
        }

        sprint.setStatus(SprintStatus.ACTIVE);
        sprint.setStartDate(startDate);
        sprint.setEndDate(endDate);

        return sprintRepository.save(sprint);
    }

    /**
     * 3. Complete a Sprint
     * Logic: Mark as COMPLETED.
     * (Future enhancement: Move unfinished issues to the next sprint/backlog)
     */
    public Sprint completeSprint(Long sprintId) {
        Sprint sprint = sprintRepository.findById(sprintId)
                .orElseThrow(() -> new RuntimeException("Sprint not found"));

        // 1. Find unfinished issues (Assuming you have a list in the entity)
        // Note: This relies on the 'issues' list being fetched.
        // If it's Lazy loaded, ensure you are in a Transaction or fetch it explicitly.
        List<Issue> issues = sprint.getIssues();

        for (Issue issue : issues) {
            // Check if issue is NOT DONE
            if (issue.getStatus() != IssueStatus.DONE) {
                // Move to Backlog
                issue.setSprint(null);
                issueRepository.save(issue);
            }
        }

        // 2. Mark Sprint as Completed
        sprint.setStatus(SprintStatus.COMPLETED);
        sprint.setEndDate(LocalDateTime.now());

        return sprintRepository.save(sprint);
    }

    /**
     * 4. Get All Sprints for a Project
     * Used for the "Backlog" view (shows History, Active, and Future sprints).
     */
    public List<Sprint> getAllSprints(Long projectId) {
        return sprintRepository.findByProjectId(projectId);
    }

    /**
     * 5. Get the Active Sprint
     * Used for the "Board" view.
     */
    public Sprint getActiveSprint(Long projectId) {
        return sprintRepository.findByProjectIdAndStatus(projectId, SprintStatus.ACTIVE)
                .orElse(null); // Return null if no sprint is running (Frontend should handle this)
    }
}
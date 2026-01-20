package com.rahul.jira.repository;

import com.rahul.jira.entity.Sprint;
import com.rahul.jira.entity.enums.SprintStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SprintRepository extends JpaRepository<Sprint, Long> {

    // 1. Fetch all sprints for a specific Project (History + Active + Future)
    // Used for the "Backlog" view where you list all sprints
    List<Sprint> findByProjectId(Long projectId);

    // 2. Fetch the specific ACTIVE sprint for a Project
    // Used for the "Board" view (only shows the active sprint)
    // Using Optional because a project might not have an active sprint yet
    Optional<Sprint> findByProjectIdAndStatus(Long projectId, SprintStatus status);

    // 3. Find all sprints with a specific status (e.g., find all PLANNED sprints)
    List<Sprint> findByProjectIdAndStatusIn(Long projectId, List<SprintStatus> statuses);
}
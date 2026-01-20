package com.rahul.jira.repository;

import com.rahul.jira.entity.Project;
import com.rahul.jira.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

    // 1. Find a project by its unique Key (e.g., "JIRA", "PAY")
    // Essential for URL navigation like /projects/PAY
    Optional<Project> findByProjectKey(String projectKey);

    // 2. Find projects owned/led by a specific User (Scrum Master)
    // Used for "Projects I Manage" view
    List<Project> findByScrumMaster(User scrumMaster);

    // 3. Find projects where a specific user is a Team Member
    // Used for "Projects I'm Involved In" view
    // The "Containing" keyword works magic on @ManyToMany lists
    List<Project> findByTeamMembersContaining(User user);

    // 4. Check if a project key already exists (Validation)
    boolean existsByProjectKey(String projectKey);
}
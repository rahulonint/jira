package com.rahul.jira.service;

import com.rahul.jira.entity.Project;
import com.rahul.jira.entity.User;
import com.rahul.jira.repository.ProjectRepository;
import com.rahul.jira.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private UserRepository userRepository;

    /**
     * 1. Create a new Project
     * Ensures the Project Key is unique and assigns a Lead (Scrum Master).
     */
    public Project createProject(Project project, Long leadId) {
        // Step 1: Validate Unique Key (e.g., "WEB" cannot exist twice)
        if (projectRepository.existsByProjectKey(project.getProjectKey())) {
            throw new RuntimeException("Project Key already exists: " + project.getProjectKey());
        }

        // Step 2: Fetch and Set the Project Lead
        User lead = userRepository.findById(leadId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + leadId));
        project.setScrumMaster(lead);

        // Step 3: Automatically add the Lead as a Team Member (Optional but recommended)
        // project.setTeamMembers(List.of(lead));

        return projectRepository.save(project);
    }

    /**
     * 2. Get Project by ID (Navigating to a project)
     */
    public Project getProjectById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found with ID: " + id));
    }

    /**
     * 3. Get All Projects (Admin view)
     */
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    /**
     * 4. Add a User to the Team
     * Crucial for collaboration.
     */
    public void addTeamMember(Long projectId, Long userId) {
        Project project = getProjectById(projectId);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));

        // Prevent adding the same user twice
        if (!project.getTeamMembers().contains(user)) {
            project.getTeamMembers().add(user);
            projectRepository.save(project);
        }
    }

    /**
     * 5. Dashboard: Get Projects where User is the Lead
     */
    public List<Project> getProjectsByLead(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return projectRepository.findByScrumMaster(user);
    }

    /**
     * 6. Dashboard: Get Projects where User is a Member
     */
    public List<Project> getProjectsForMember(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return projectRepository.findByTeamMembersContaining(user);
    }

    /**
     * 7. Delete Project
     */
    public void deleteProject(Long id) {
        if (!projectRepository.existsById(id)) {
            throw new RuntimeException("Project not found with ID: " + id);
        }
        projectRepository.deleteById(id);
    }
}
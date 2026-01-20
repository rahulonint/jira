package com.rahul.jira.controller;

import com.rahul.jira.entity.Project;
import com.rahul.jira.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "*") // Allows your future Angular frontend to connect
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    // 1. Create Project
    // POST http://localhost:8080/api/projects?leadId=1
    @PostMapping
    public ResponseEntity<?> createProject(@RequestBody Project project, @RequestParam Long leadId) {
        try {
            Project newProject = projectService.createProject(project, leadId);
            return ResponseEntity.ok(newProject);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 2. Get Project Details
    // GET http://localhost:8080/api/projects/1
    @GetMapping("/{id}")
    public ResponseEntity<?> getProject(@PathVariable Long id) {
        try {
            Project project = projectService.getProjectById(id);
            return ResponseEntity.ok(project);
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    // 3. Add Team Member
    // POST http://localhost:8080/api/projects/1/members/2
    // Adds User ID 2 to Project ID 1
    @PostMapping("/{projectId}/members/{userId}")
    public ResponseEntity<?> addTeamMember(@PathVariable Long projectId, @PathVariable Long userId) {
        try {
            projectService.addTeamMember(projectId, userId);
            return ResponseEntity.ok("User added to project successfully.");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 4. Get Projects Managed by User (Dashboard)
    // GET http://localhost:8080/api/projects/lead/1
    @GetMapping("/lead/{userId}")
    public List<Project> getProjectsByLead(@PathVariable Long userId) {
        return projectService.getProjectsByLead(userId);
    }

    // 5. Get Projects User is a Member of (Dashboard)
    // GET http://localhost:8080/api/projects/member/2
    @GetMapping("/member/{userId}")
    public List<Project> getProjectsForMember(@PathVariable Long userId) {
        return projectService.getProjectsForMember(userId);
    }

    // 6. Delete Project
    // DELETE http://localhost:8080/api/projects/1
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProject(@PathVariable Long id) {
        try {
            projectService.deleteProject(id);
            return ResponseEntity.ok("Project deleted successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }
}
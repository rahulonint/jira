package com.rahul.jira.controller;

import com.rahul.jira.entity.Sprint;
import com.rahul.jira.service.SprintService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/sprints")
@CrossOrigin(origins = "*")
public class SprintController {

    @Autowired
    private SprintService sprintService;

    // 1. Create a new Sprint
    // POST http://localhost:8080/api/sprints?projectId=1
    @PostMapping
    public ResponseEntity<?> createSprint(@RequestBody Sprint sprint, @RequestParam Long projectId) {
        try {
            Sprint createdSprint = sprintService.createSprint(sprint, projectId);
            return ResponseEntity.ok(createdSprint);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 2. Start a Sprint (Change status to ACTIVE)
    // POST http://localhost:8080/api/sprints/2/start
    // Body: { "startDate": "2026-01-20T09:00:00", "endDate": "2026-02-03T17:00:00" }
    @PostMapping("/{id}/start")
    public ResponseEntity<?> startSprint(@PathVariable Long id, @RequestBody Map<String, String> dates) {
        try {
            // Parse the incoming strings to LocalDateTime
            LocalDateTime start = LocalDateTime.parse(dates.get("startDate"));
            LocalDateTime end = LocalDateTime.parse(dates.get("endDate"));

            Sprint sprint = sprintService.startSprint(id, start, end);
            return ResponseEntity.ok(sprint);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error starting sprint: " + e.getMessage());
        }
    }

    // 3. Complete a Sprint
    // POST http://localhost:8080/api/sprints/2/complete
    @PostMapping("/{id}/complete")
    public ResponseEntity<?> completeSprint(@PathVariable Long id) {
        try {
            Sprint sprint = sprintService.completeSprint(id);
            return ResponseEntity.ok(sprint);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 4. Get All Sprints for a Project (Backlog View)
    // GET http://localhost:8080/api/sprints/project/1
    @GetMapping("/project/{projectId}")
    public List<Sprint> getSprintsByProject(@PathVariable Long projectId) {
        return sprintService.getAllSprints(projectId);
    }

    // 5. Get Active Sprint for a Project (Board View)
    // GET http://localhost:8080/api/sprints/project/1/active
    @GetMapping("/project/{projectId}/active")
    public ResponseEntity<?> getActiveSprint(@PathVariable Long projectId) {
        Sprint activeSprint = sprintService.getActiveSprint(projectId);
        if (activeSprint != null) {
            return ResponseEntity.ok(activeSprint);
        } else {
            // Returning 204 No Content is standard when nothing is found but it's not an error
            return ResponseEntity.noContent().build();
        }
    }
}
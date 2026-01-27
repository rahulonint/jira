package com.rahul.jira.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties; // Import this
import com.rahul.jira.entity.enums.SprintStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "sprints")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Sprint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    private SprintStatus status = SprintStatus.PLANNED;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    @ToString.Exclude // Prevent Lombok infinite loop
    @JsonIgnoreProperties({"sprints", "issues"}) // Stop Recursion: Don't show the project's other sprints/issues
    private Project project;

    @OneToMany(mappedBy = "sprint")
    @ToString.Exclude // Prevent Lombok infinite loop
    @JsonIgnoreProperties({"sprint", "project"}) // CRITICAL FIX: Inside these issues, hide the 'sprint' and 'project' fields
    private List<Issue> issues;

    private LocalDateTime startDate;
    private LocalDateTime endDate;
}
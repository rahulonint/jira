package com.rahul.jira.entity;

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
    private SprintStatus status= SprintStatus.PLANNED; // e.g., "ACTIVE", "COMPLETED"

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @OneToMany(mappedBy = "sprint")
    private List<Issue> issues;

    private LocalDateTime startDate; // e.g., "Monday 9 AM"
    private LocalDateTime endDate;   // e.g., "Next Friday 5 PM"
}
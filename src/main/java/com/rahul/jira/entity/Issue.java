package com.rahul.jira.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties; // Import this
import com.rahul.jira.entity.enums.IssuePriority;
import com.rahul.jira.entity.enums.IssueStatus;
import com.rahul.jira.entity.enums.IssueType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "issues")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Issue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Enumerated(EnumType.STRING)
    private IssueType type;

    @Enumerated(EnumType.STRING)
    private IssueStatus status = IssueStatus.TODO;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IssuePriority priority = IssuePriority.MEDIUM;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    @ToString.Exclude
    @JsonIgnoreProperties({"issues", "sprints"}) // Stop Recursion
    private Project project;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sprint_id")
    @ToString.Exclude
    @JsonIgnoreProperties("issues") // CRITICAL FIX: If we see the Sprint, don't list all its issues again
    private Sprint sprint;

    @ManyToOne
    @JoinColumn(name = "reporter_id", nullable = false)
    @JsonIgnoreProperties("password") // Security: Don't show reporter's password
    private User reporter;

    @ManyToOne
    @JoinColumn(name = "assignee_id")
    @JsonIgnoreProperties("password") // Security
    private User assignee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    @ToString.Exclude
    @JsonIgnoreProperties("subtasks")
    private Issue parent;

    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL)
    @ToString.Exclude
    @JsonIgnoreProperties("parent")
    private List<Issue> subtasks;

    @OneToMany(mappedBy = "issue", cascade = CascadeType.ALL)
    private List<Comment> comments;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    private LocalDate dueDate;
}
package com.data.project.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Table(
        name = "assessment_results",
        uniqueConstraints = @UniqueConstraint(columnNames = {"assignment_id", "round_id", "criterion_id"})
)
public class AssessmentResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "result_id")
    private Integer resultId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "assignment_id", referencedColumnName = "assignment_id")
    private InternshipAssignment assignment;

    @ManyToOne(optional = false)
    @JoinColumn(name = "round_id", referencedColumnName = "round_id")
    private AssessmentRound round;

    @ManyToOne(optional = false)
    @JoinColumn(name = "criterion_id", referencedColumnName = "criterion_id")
    private EvaluationCriteria criterion;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal score;

    @Lob
    private String comments;

    @ManyToOne(optional = false)
    @JoinColumn(name = "evaluatedBy", nullable = false, referencedColumnName = "user_id")
    private User mentorEvaluator;

    @Column(nullable = false, updatable = false)
    private LocalDateTime evaluationDate;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        this.evaluationDate = this.createdAt = this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}

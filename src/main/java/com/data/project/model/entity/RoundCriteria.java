package com.data.project.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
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
@Table(name = "round_criterias")
public class RoundCriteria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "round_criterion_id")
    private Integer roundCriterionID;

    @ManyToOne
    @JoinColumn(name = "round_id", referencedColumnName = "round_id")
    private AssessmentRound assessmentRound;

    @ManyToOne
    @JoinColumn(name = "criterion_id", referencedColumnName = "criterion_id")
    private EvaluationCriteria criterion;

    @Column(nullable = false, precision = 5, scale = 2)
    @Min(0)
    private BigDecimal weight;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}

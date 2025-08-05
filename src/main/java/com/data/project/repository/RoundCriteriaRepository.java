package com.data.project.repository;

import com.data.project.model.entity.AssessmentRound;
import com.data.project.model.entity.EvaluationCriteria;
import com.data.project.model.entity.RoundCriteria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoundCriteriaRepository extends JpaRepository<RoundCriteria, Integer> {
    boolean existsByCriterionAndAssessmentRound(EvaluationCriteria criterion, AssessmentRound assessmentRound);
}

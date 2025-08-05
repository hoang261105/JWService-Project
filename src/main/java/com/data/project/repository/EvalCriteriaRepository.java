package com.data.project.repository;

import com.data.project.model.entity.EvaluationCriteria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EvalCriteriaRepository extends JpaRepository<EvaluationCriteria, Integer> {
    boolean existsByCriterionName(String criterionName);
}

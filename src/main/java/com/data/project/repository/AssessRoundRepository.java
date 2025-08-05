package com.data.project.repository;

import com.data.project.model.entity.AssessmentRound;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssessRoundRepository extends JpaRepository<AssessmentRound, Integer> {
    Page<AssessmentRound> getAssessmentRoundsByInternshipPhase_PhaseID(Integer phaseId, Pageable pageable);
}

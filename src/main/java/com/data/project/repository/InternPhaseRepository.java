package com.data.project.repository;

import com.data.project.model.entity.InternshipPhase;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InternPhaseRepository extends JpaRepository<InternshipPhase, Integer> {
    boolean existsByPhaseName(String phaseName);
}

package com.data.project.service;

import com.data.project.model.dto.request.InternPhaseDTO;
import com.data.project.model.entity.InternshipPhase;
import org.springframework.data.domain.Page;

public interface InternPhaseService {
    Page<InternshipPhase> getAllInternPhases(int page, int size);

    InternshipPhase getInternPhaseById(int id);

    InternshipPhase add(InternPhaseDTO internPhaseDTO);

    InternshipPhase update(int id, InternPhaseDTO internPhaseDTO);

    boolean delete(int id);
}

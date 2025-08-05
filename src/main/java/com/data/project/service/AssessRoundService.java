package com.data.project.service;

import com.data.project.model.dto.request.AssessRoundDTO;
import com.data.project.model.dto.request.CreateAssessmentRoundRequestDTO;
import com.data.project.model.entity.AssessmentRound;
import org.springframework.data.domain.Page;

public interface AssessRoundService {
    Page<AssessmentRound> getAllAssessRoundById(int page, int size, Integer roundId);

    AssessmentRound getAssessmentRoundById(int roundId);

    void createAssessmentRound(CreateAssessmentRoundRequestDTO request);

    AssessmentRound update(int roundId, AssessRoundDTO assessRoundDTO);

    boolean delete(int roundId);
}

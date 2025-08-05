package com.data.project.service;

import com.data.project.model.dto.request.AssessResultDTO;
import com.data.project.model.dto.request.AssessResultRequest;
import com.data.project.model.entity.AssessmentResult;
import com.data.project.model.entity.User;
import org.springframework.data.domain.Page;

public interface AssessmentResultService {
    Page<AssessResultDTO> getAllAssessmentResult(int page, int size, User currentUser);

    AssessmentResult create(AssessResultRequest assessResultRequest);

    AssessmentResult update(int id, AssessResultRequest assessResultRequest, User currentUser);

    AssessmentResult getAssessResultById(int id);
}

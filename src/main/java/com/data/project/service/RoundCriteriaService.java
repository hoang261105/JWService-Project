package com.data.project.service;

import com.data.project.model.dto.request.RoundCriteriaDTO;
import com.data.project.model.entity.RoundCriteria;
import org.springframework.data.domain.Page;

public interface RoundCriteriaService {
    Page<RoundCriteria> getAllRoundCriteria(int page, int size);

    RoundCriteria getRoundCriteriaById(int id);

    RoundCriteria add(RoundCriteriaDTO roundCriteriaDTO);

    RoundCriteria update(int id, RoundCriteriaDTO roundCriteriaDTO);

    boolean delete(int id);
}

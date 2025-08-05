package com.data.project.service;

import com.data.project.model.dto.request.EvalCriteriaDTO;
import com.data.project.model.entity.EvaluationCriteria;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface EvalCriteriaService {
    Page<EvaluationCriteria> getAllCriteria(int page, int size);

    EvaluationCriteria getEvaluationCriteriaById(Integer id);

    EvaluationCriteria add(EvalCriteriaDTO evalCriteriaDTO);

    EvaluationCriteria update(int id, EvalCriteriaDTO evalCriteriaDTO);

    boolean delete(Integer id);
}

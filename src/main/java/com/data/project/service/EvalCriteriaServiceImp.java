package com.data.project.service;

import com.data.project.model.dto.request.EvalCriteriaDTO;
import com.data.project.model.entity.EvaluationCriteria;
import com.data.project.repository.EvalCriteriaRepository;
import com.data.project.security.exception.CustomValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class EvalCriteriaServiceImp implements EvalCriteriaService {
    @Autowired
    private EvalCriteriaRepository evalCriteriaRepository;

    @Override
    public Page<EvaluationCriteria> getAllCriteria(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return evalCriteriaRepository.findAll(pageable);
    }

    @Override
    public EvaluationCriteria getEvaluationCriteriaById(Integer id) {
        return evalCriteriaRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Không tìm thấy!"));
    }

    @Override
    public EvaluationCriteria add(EvalCriteriaDTO evalCriteriaDTO) {
        Map<String, String> errors = new HashMap<>();

        if (evalCriteriaRepository.existsByCriterionName(evalCriteriaDTO.getCriterionName())) {
            errors.put("criterionName", "Tên tiêu chí đã tồn tại!");
        }

        if (!errors.isEmpty()) {
            throw new CustomValidationException(errors);
        }

        EvaluationCriteria evaluationCriteria = EvaluationCriteria.builder()
                .criterionName(evalCriteriaDTO.getCriterionName())
                .description(evalCriteriaDTO.getDescription())
                .maxScore(evalCriteriaDTO.getMaxScore())
                .build();
        return evalCriteriaRepository.save(evaluationCriteria);
    }

    @Override
    public EvaluationCriteria update(int id, EvalCriteriaDTO evalCriteriaDTO) {
        Map<String, String> errors = new HashMap<>();
        EvaluationCriteria evaluationCriteria = getEvaluationCriteriaById(id);

        if (!evaluationCriteria.getCriterionName().equals(evalCriteriaDTO.getCriterionName())
            && evalCriteriaRepository.existsByCriterionName(evalCriteriaDTO.getCriterionName())) {
            errors.put("criterionName", "Tên tiêu chí đã tồn tại!");
        }

        if (!errors.isEmpty()) {
            throw new CustomValidationException(errors);
        }

        evaluationCriteria.setCriterionName(evalCriteriaDTO.getCriterionName());
        evaluationCriteria.setDescription(evalCriteriaDTO.getDescription());
        evaluationCriteria.setMaxScore(evalCriteriaDTO.getMaxScore());
        return evalCriteriaRepository.save(evaluationCriteria);
    }

    @Override
    public boolean delete(Integer id) {
        EvaluationCriteria evaluationCriteria = getEvaluationCriteriaById(id);
        evalCriteriaRepository.delete(evaluationCriteria);
        return true;
    }
}

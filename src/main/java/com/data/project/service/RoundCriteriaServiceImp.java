package com.data.project.service;

import com.data.project.model.dto.request.RoundCriteriaDTO;
import com.data.project.model.entity.AssessmentRound;
import com.data.project.model.entity.EvaluationCriteria;
import com.data.project.model.entity.RoundCriteria;
import com.data.project.repository.AssessRoundRepository;
import com.data.project.repository.EvalCriteriaRepository;
import com.data.project.repository.RoundCriteriaRepository;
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
public class RoundCriteriaServiceImp implements RoundCriteriaService{
    @Autowired
    private RoundCriteriaRepository roundCriteriaRepository;

    @Autowired
    private AssessRoundRepository assessRoundRepository;

    @Autowired
    private EvalCriteriaRepository evalCriteriaRepository;

    @Override
    public Page<RoundCriteria> getAllRoundCriteria(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return roundCriteriaRepository.findAll(pageable);
    }

    @Override
    public RoundCriteria getRoundCriteriaById(int id) {
        return roundCriteriaRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Không tìm thấy!"));
    }

    @Override
    public RoundCriteria add(RoundCriteriaDTO roundCriteriaDTO) {
        Map<String, String> errors = new HashMap<>();

        EvaluationCriteria evaluationCriteria = evalCriteriaRepository.findById(roundCriteriaDTO.getCriterionId())
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy!"));

        AssessmentRound assessmentRound = assessRoundRepository.findById(roundCriteriaDTO.getAssessRoundId())
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy đợt đánh giá!"));

        if (roundCriteriaRepository.existsByCriterionAndAssessmentRound(evaluationCriteria, assessmentRound)){
            errors.put("criterion", "Tiêu chí đánh giá này đã tồn tại trong đợt đánh giá!");
        }

        if (!errors.isEmpty()){
            throw new CustomValidationException(errors);
        }

        RoundCriteria roundCriteria = RoundCriteria.builder()
                .assessmentRound(assessmentRound)
                .criterion(evaluationCriteria)
                .weight(roundCriteriaDTO.getWeight())
                .build();
        return roundCriteriaRepository.save(roundCriteria);
    }

    @Override
    public RoundCriteria update(int id, RoundCriteriaDTO roundCriteriaDTO) {
        EvaluationCriteria evaluationCriteria = evalCriteriaRepository.findById(roundCriteriaDTO.getCriterionId())
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy!"));

        AssessmentRound assessmentRound = assessRoundRepository.findById(roundCriteriaDTO.getAssessRoundId())
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy đợt đánh giá!"));
        RoundCriteria roundCriteria = getRoundCriteriaById(id);
        roundCriteria.setAssessmentRound(assessmentRound);
        roundCriteria.setCriterion(evaluationCriteria);
        roundCriteria.setWeight(roundCriteriaDTO.getWeight());
        return roundCriteriaRepository.save(roundCriteria);
    }

    @Override
    public boolean delete(int id) {
        RoundCriteria roundCriteria = getRoundCriteriaById(id);
        roundCriteriaRepository.delete(roundCriteria);
        return true;
    }
}

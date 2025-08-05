package com.data.project.service;

import com.data.project.model.dto.request.AssessRoundDTO;
import com.data.project.model.dto.request.CreateAssessmentRoundRequestDTO;
import com.data.project.model.entity.AssessmentRound;
import com.data.project.model.entity.EvaluationCriteria;
import com.data.project.model.entity.InternshipPhase;
import com.data.project.model.entity.RoundCriteria;
import com.data.project.repository.AssessRoundRepository;
import com.data.project.repository.EvalCriteriaRepository;
import com.data.project.repository.InternPhaseRepository;
import com.data.project.repository.RoundCriteriaRepository;
import com.data.project.security.exception.CustomValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
public class AssessRoundServiceImp implements AssessRoundService{
    @Autowired
    private AssessRoundRepository assessRoundRepository;

    @Autowired
    private InternPhaseRepository internPhaseRepository;

    @Autowired
    private EvalCriteriaRepository evalCriteriaRepository;

    @Autowired
    private RoundCriteriaRepository roundCriteriaRepository;

    @Override
    public Page<AssessmentRound> getAllAssessRoundById(int page, int size, Integer phaseId) {
        Pageable pageable = PageRequest.of(page, size);

        if(phaseId == null){
            return assessRoundRepository.findAll(pageable);
        }

        return assessRoundRepository.getAssessmentRoundsByInternshipPhase_PhaseID(phaseId, pageable);
    }

    @Override
    public AssessmentRound getAssessmentRoundById(int roundId) {
        return assessRoundRepository.findById(roundId).orElseThrow(() -> new NoSuchElementException("Không tìm thấy đợt đánh giá!"));
    }

    @Override
    public void createAssessmentRound(CreateAssessmentRoundRequestDTO request) {
        Map<String, String> errors = new HashMap<>();

        InternshipPhase phase = internPhaseRepository.findById(request.getPhaseId())
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy phase với ID: " + request.getPhaseId()));

        if (request.getStartDate().isAfter(request.getEndDate())){
            errors.put("errorDate", "Ngày bắt đầu phải nhỏ hơn ngày kết thúc!");
        }

        if (!errors.isEmpty()){
            throw new CustomValidationException(errors);
        }

        AssessmentRound round = AssessmentRound.builder()
                .internshipPhase(phase)
                .roundName(request.getRoundName())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .description(request.getDescription())
                .isActive(true)
                .build();

        assessRoundRepository.save(round);

        List<RoundCriteria> roundCriterias = request.getCriterias().stream()
                .map(item -> {
                    EvaluationCriteria criterion = evalCriteriaRepository.findById(item.getCriterionId())
                            .orElseThrow(() -> new NoSuchElementException("Không tìm thấy criterion với ID: " + item.getCriterionId()));
                    return RoundCriteria.builder()
                            .assessmentRound(round)
                            .criterion(criterion)
                            .weight(item.getWeight())
                            .build();
                })
                .collect(Collectors.toList());

        roundCriteriaRepository.saveAll(roundCriterias);
    }

    @Override
    public AssessmentRound update(int roundId, AssessRoundDTO assessRoundDTO) {
        Map<String, String> errors = new HashMap<>();
        AssessmentRound assessmentRound = getAssessmentRoundById(roundId);

        if (assessRoundDTO.getStartDate().isAfter(assessRoundDTO.getEndDate())){
            errors.put("errorDate", "Ngày bắt đầu phải nhỏ hơn ngày kết thúc!");
        }

        if (!errors.isEmpty()){
            throw new CustomValidationException(errors);
        }
        InternshipPhase phase = internPhaseRepository.findById(assessRoundDTO.getPhaseId())
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy phase với ID: " + assessRoundDTO.getPhaseId()));

        assessmentRound.setInternshipPhase(phase);
        assessmentRound.setRoundName(assessRoundDTO.getRoundName());
        assessmentRound.setStartDate(assessRoundDTO.getStartDate());
        assessmentRound.setEndDate(assessRoundDTO.getEndDate());
        assessmentRound.setDescription(assessRoundDTO.getDescription());
        return assessRoundRepository.save(assessmentRound);
    }

    @Override
    public boolean delete(int roundId) {
        AssessmentRound assessmentRound = getAssessmentRoundById(roundId);
        assessRoundRepository.delete(assessmentRound);
        return true;
    }
}

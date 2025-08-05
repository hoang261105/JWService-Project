package com.data.project.service;

import com.data.project.model.dto.request.AssessResultDTO;
import com.data.project.model.dto.request.AssessResultRequest;
import com.data.project.model.entity.*;
import com.data.project.repository.*;
import com.data.project.security.exception.CustomValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class AssessmentResultServiceImp implements AssessmentResultService {
    @Autowired
    private AssessmentResultRepository assessmentResultRepository;

    @Autowired
    private InternshipAssignmentRepository internshipAssignmentRepository;

    @Autowired
    private AssessRoundRepository assessRoundRepository;

    @Autowired
    private EvalCriteriaRepository evalCriteriaRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Page<AssessResultDTO> getAllAssessmentResult(int page, int size, User currentUser) {
        Pageable pageable = PageRequest.of(page, size);
        Role role = currentUser.getRole();

        Page<AssessmentResult> resultPage;

        switch (role) {
            case ADMIN:
                resultPage = assessmentResultRepository.findAll(pageable);
                break;

            case MENTOR:
                resultPage = assessmentResultRepository.findByMentorEvaluator_Id(currentUser.getId(), pageable);
                break;

            case STUDENT:
                resultPage = assessmentResultRepository.findByAssignment_Student_StudentId(currentUser.getId(), pageable);
                break;

            default:
                throw new AccessDeniedException("Bạn không có quyền truy cập.");
        }

        return resultPage.map(this::convertToDTO);
    }

    @Override
    public AssessmentResult create(AssessResultRequest assessResultRequest) {
        Map<String, String> errors = new HashMap<>();

        InternshipAssignment internshipAssignment = internshipAssignmentRepository.findById(assessResultRequest.getAssignmentId())
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy phân công thực tập!"));

        AssessmentRound assessmentRound = assessRoundRepository.findById(assessResultRequest.getRoundId())
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy đợt đánh giá!"));

        EvaluationCriteria evaluationCriteria = evalCriteriaRepository.findById(assessResultRequest.getCriterionId())
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy tiêu chí đánh giá!"));

        if (internshipAssignment.getStatus() != AssignmentStatus.COMPLETED){
            errors.put("error", "Sinh viên này chưa hoàn thành thực tập, không thể đánh giá!");
        }

        if (assessmentResultRepository.existsByAssignmentAndRoundAndCriterion(internshipAssignment, assessmentRound, evaluationCriteria)){
            errors.put("duplicate", "Kết quả đánh giá này đã tồn tại!");
        }

        if (!errors.isEmpty()) {
            throw new CustomValidationException(errors);
        }

        User user = userRepository.findById(assessResultRequest.getMentorId())
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy giảng viên!"));

        AssessmentResult assessmentResult = AssessmentResult.builder()
                .assignment(internshipAssignment)
                .round(assessmentRound)
                .criterion(evaluationCriteria)
                .score(assessResultRequest.getScore())
                .comments(assessResultRequest.getComments())
                .evaluationDate(LocalDateTime.now())
                .mentorEvaluator(user)
                .build();
        return assessmentResultRepository.save(assessmentResult);
    }

    @Override
    public AssessmentResult update(int id, AssessResultRequest assessResultRequest, User currentUser) {
        Role role = currentUser.getRole();
        AssessmentResult assessmentResult = getAssessResultById(id);

        InternshipAssignment internshipAssignment = internshipAssignmentRepository.findById(assessResultRequest.getAssignmentId())
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy phân công thực tập!"));

        AssessmentRound assessmentRound = assessRoundRepository.findById(assessResultRequest.getRoundId())
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy đợt đánh giá!"));

        EvaluationCriteria evaluationCriteria = evalCriteriaRepository.findById(assessResultRequest.getCriterionId())
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy tiêu chí đánh giá!"));

        User user = userRepository.findById(assessResultRequest.getMentorId())
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy giảng viên!"));

        if (role == Role.MENTOR){
            if (assessmentResult.getMentorEvaluator().getId() == currentUser.getId()) {
                assessmentResult.setAssignment(internshipAssignment);
                assessmentResult.setRound(assessmentRound);
                assessmentResult.setCriterion(evaluationCriteria);
                assessmentResult.setMentorEvaluator(user);
                assessmentResult.setScore(assessResultRequest.getScore());
                assessmentResult.setComments(assessResultRequest.getComments());
                return assessmentResultRepository.save(assessmentResult);
            }

            throw new AccessDeniedException("Bạn không có quyền vào đánh giá của ngươi khác!");
        } else {
            throw new AccessDeniedException("Bạn k có quyền truy cập!");
        }
    }

    @Override
    public AssessmentResult getAssessResultById(int id) {
        return assessmentResultRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Không tìm thấy đánh giá chi tiết!"));
    }

    private AssessResultDTO convertToDTO(AssessmentResult detail) {
        return AssessResultDTO.builder()
                .resultId(detail.getResultId())
                .assignmentId(detail.getAssignment().getAssignmentId())
                .roundId(detail.getRound().getRoundId())
                .roundName(detail.getRound().getRoundName())
                .criterionId(detail.getCriterion().getCriterionId())
                .criterionName(detail.getCriterion().getCriterionName())
                .score(detail.getScore())
                .comments(detail.getComments())
                .mentorId(detail.getMentorEvaluator().getId())
                .mentorName(detail.getMentorEvaluator().getFullName())
                .evaluationDate(detail.getEvaluationDate())
                .build();
    }

}

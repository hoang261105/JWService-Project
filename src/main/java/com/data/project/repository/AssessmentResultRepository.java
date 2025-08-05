package com.data.project.repository;

import com.data.project.model.entity.AssessmentResult;
import com.data.project.model.entity.AssessmentRound;
import com.data.project.model.entity.EvaluationCriteria;
import com.data.project.model.entity.InternshipAssignment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssessmentResultRepository extends JpaRepository<AssessmentResult, Integer> {
    // Lấy kết quả theo mentor đánh giá
    Page<AssessmentResult> findByMentorEvaluator_Id(Integer mentorId, Pageable pageable);

    // Lấy kết quả theo sinh viên được giao thực tập
    Page<AssessmentResult> findByAssignment_Student_StudentId(Integer studentId, Pageable pageable);

    boolean existsByAssignmentAndRoundAndCriterion(InternshipAssignment assignment, AssessmentRound round, EvaluationCriteria criterion);

}

package com.data.project.repository;

import com.data.project.model.entity.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InternshipAssignmentRepository extends JpaRepository<InternshipAssignment, Integer> {
    Page<InternshipAssignment> findByMentor(Mentor mentor, Pageable pageable);

    Page<InternshipAssignment> findByStudent(Student student, Pageable pageable);

    boolean existsByStudentAndInternshipPhase(Student student, InternshipPhase internshipPhase);
}

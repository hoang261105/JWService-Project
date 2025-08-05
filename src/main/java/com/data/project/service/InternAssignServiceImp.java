package com.data.project.service;

import com.data.project.model.dto.request.InternAssignRequest;
import com.data.project.model.dto.request.InternshipAssignmentDTO;
import com.data.project.model.dto.request.StatusUpdate;
import com.data.project.model.entity.*;
import com.data.project.repository.InternPhaseRepository;
import com.data.project.repository.InternshipAssignmentRepository;
import com.data.project.repository.MentorRepository;
import com.data.project.repository.StudentRepository;
import com.data.project.security.exception.CustomValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class InternAssignServiceImp implements InternAssignService{
    @Autowired
    private InternshipAssignmentRepository internshipAssignmentRepository;

    @Autowired
    private MentorRepository mentorRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private InternPhaseRepository internPhaseRepository;

    @Override
    public Page<InternshipAssignment> getInternAssignByRoleAndId(int page, int size, User currentUser) {
        Pageable pageable = PageRequest.of(page, size);

        Role role = currentUser.getRole();

        if (role == Role.ADMIN) {
            return internshipAssignmentRepository.findAll(pageable);
        }  else if (role == Role.MENTOR) {
            Mentor mentor = mentorRepository.findById(currentUser.getId())
                    .orElseThrow(() -> new NoSuchElementException("Mentor không tồn tại"));
            return internshipAssignmentRepository.findByMentor(mentor, pageable);
        } else if (role == Role.STUDENT){
            Student student = studentRepository.findById(currentUser.getId())
                    .orElseThrow(() -> new NoSuchElementException("Khong tìm thấy sinh viên!"));
            return internshipAssignmentRepository.findByStudent(student, pageable);
        }

        throw new AccessDeniedException("Bạn không có quyền truy cập!");
    }

    @Override
    public InternshipAssignmentDTO getInternshipAssignmentById(int id, User currentUser) {
        InternshipAssignment assignment = internshipAssignmentRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Phân công không tồn tại"));

        Role role = currentUser.getRole();

        if (role == Role.ADMIN){
            return mapToDTO(assignment);
        } else if (role == Role.MENTOR) {
            if (assignment.getMentor().getUser().getId() != currentUser.getId()){
                throw new AccessDeniedException("Bạn không có quyền truy cập phân công này");
            }
            return mapToDTO(assignment);
        } else if (role == Role.STUDENT) {
            if (assignment.getStudent().getUser().getId() != currentUser.getId()){
                throw new AccessDeniedException("Bạn không có quyền truy cập phân công này");
            }
            return mapToDTO(assignment);
        }

        throw new AccessDeniedException("Vai trò không hợp lệ");
    }

    @Override
    public InternshipAssignment add(InternAssignRequest internAssignRequest) {
        Map<String, String> errors = new HashMap<>();

        Mentor mentor = mentorRepository.findById(internAssignRequest.getMentorId())
                .orElseThrow(() -> new NoSuchElementException("Mentor không tồn tại"));

        Student student = studentRepository.findById(internAssignRequest.getStudentId())
                .orElseThrow(() -> new NoSuchElementException("Khong tìm thấy sinh viên!"));

        InternshipPhase internshipPhase = internPhaseRepository.findById(internAssignRequest.getPhaseId())
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy giai đoạn thưc tập!"));

        if (internshipAssignmentRepository.existsByStudentAndInternshipPhase(student, internshipPhase)) {
            errors.put("student", "Sinh viên đã được phân công trong giai đoạn thực tập này!");
        }

        if (!errors.isEmpty()) {
            throw new CustomValidationException(errors);
        }

        InternshipAssignment internshipAssignment = InternshipAssignment.builder()
                .mentor(mentor)
                .student(student)
                .internshipPhase(internshipPhase)
                .status(AssignmentStatus.PENDING)
                .build();
        return internshipAssignmentRepository.save(internshipAssignment);
    }

    @Override
    public InternshipAssignment updateStatus(int id, StatusUpdate statusUpdate) {
        InternshipAssignment internshipAssignment = internshipAssignmentRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy phân công thực tập!"));
        internshipAssignment.setStatus(statusUpdate.getStatus());
        return internshipAssignmentRepository.save(internshipAssignment);
    }

    public InternshipAssignmentDTO mapToDTO(InternshipAssignment assignment) {
        return InternshipAssignmentDTO.builder()
                .assignmentId(assignment.getAssignmentId())
                .mentorName(assignment.getMentor().getUser().getFullName())
                .studentName(assignment.getStudent().getUser().getFullName())
                .phaseName(assignment.getInternshipPhase().getPhaseName())
                .status(assignment.getStatus())
                .assignedDate(assignment.getAssignedDate())
                .build();
    }

}

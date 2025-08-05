package com.data.project.service;

import com.data.project.model.dto.request.StudentDTO;
import com.data.project.model.entity.*;
import com.data.project.repository.InternshipAssignmentRepository;
import com.data.project.repository.MentorRepository;
import com.data.project.repository.StudentRepository;
import com.data.project.repository.UserRepository;
import com.data.project.security.exception.CustomValidationException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class StudentServiceImp implements StudentService{
    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private MentorRepository mentorRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private InternshipAssignmentRepository internshipAssignmentRepository;

    @Override
    public Page<Student> getStudentForCurrentUser(int page, int size, User currentUser) {
        Pageable pageable;
        if (currentUser.getRole() == Role.ADMIN){
            pageable = PageRequest.of(page, size);
            return studentRepository.findAll(pageable);
        } else if (currentUser.getRole() == Role.MENTOR){
            pageable = PageRequest.of(page, size);
            Mentor mentor = mentorRepository.findById(currentUser.getId())
                    .orElseThrow(() -> new NoSuchElementException("Mentor không tồn tại"));

            Page<InternshipAssignment> assignments = internshipAssignmentRepository.findByMentor(mentor, pageable);

            // Lấy danh sách sinh viên từ các assignment
            List<Student> students = assignments.stream()
                    .map(InternshipAssignment::getStudent)
                    .distinct()
                    .toList();

            return new PageImpl<>(students, pageable, assignments.getTotalElements());
        } else{
            throw new AccessDeniedException("Bạn không có quyền truy cập!");
        }
    }

    @Override
    public Student getStudentById(int id, User currentUser) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy sinh viên với ID: " + id));

        Mentor mentor = mentorRepository.findById(currentUser.getId())
                .orElseThrow(() -> new NoSuchElementException("Mentor không tồn tại"));

        Role role = currentUser.getRole();

        if (role == Role.ADMIN) {
            return student;
        }

        if (role == Role.MENTOR) {
            // Mentor chỉ xem sv mình phụ trách
            if (mentor.getMentorId() != null &&
                    mentor.getMentorId() == currentUser.getId()) {
                return student;
            }
            throw new AccessDeniedException("Bạn không có quyền truy cập sinh viên này!");
        }

        if (role == Role.STUDENT) {
            if (student.getUser().getId() == currentUser.getId()) {
                return student;
            }
            throw new AccessDeniedException("Bạn chỉ có thể xem thông tin của chính mình!");
        }

        throw new AccessDeniedException("Bạn không có quyền truy cập!");
    }

    @Override
    public Student addStudent(StudentDTO studentDTO) {
        Map<String, String> errors = new HashMap<>();

        if (studentRepository.existsByStudentCode(studentDTO.getStudentCode())) {
            errors.put("studentCode", "Mã sinh viên đã tồn tại!");
        }

        User user = userRepository.findById(studentDTO.getStudentId())
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy user!"));

        if (user.getRole() != Role.STUDENT){
            errors.put("user", "Không tồn tại student có id là " + studentDTO.getStudentId());
        }

        if (!errors.isEmpty()) {
            throw new CustomValidationException(errors);
        }

        Student student = Student.builder()
                .user(user)
                .studentCode(studentDTO.getStudentCode())
                .major(studentDTO.getMajor())
                .className(studentDTO.getClassName())
                .dateOfBirth(studentDTO.getDateOfBirth())
                .address(studentDTO.getAddress())
                .build();
        return studentRepository.save(student);
    }

    @Override
    public Student getCurrentStudent(int id) {
        return studentRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Không tìm thấy sinh viên với ID: " + id));
    }

    @Override
    public Student update(int id, StudentDTO studentDTO) {
        Map<String, String> errors = new HashMap<>();
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentEmail = authentication.getName();

        User currentUser = userRepository.findByEmail(currentEmail)
                .orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy người dùng đang đăng nhập!"));

        Student student = getCurrentStudent(id);

        if (currentUser.getRole() != Role.ADMIN && student.getUser().getId() != currentUser.getId()) {
            throw new AccessDeniedException("Bạn không có quyền cập nhật sinh viên này!");
        }

        if (!student.getStudentCode().equals(studentDTO.getStudentCode())
                && studentRepository.existsByStudentCode(studentDTO.getStudentCode())) {
            errors.put("studentCode", "Mã sinh viên đã tồn tại!");
        }

        if (!errors.isEmpty()) {
            throw new CustomValidationException(errors);
        }

        User user = userRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Không tìm thấy sinh viên!"));

        student.setUser(user);
        student.setStudentCode(studentDTO.getStudentCode());
        student.setMajor(studentDTO.getMajor());
        student.setClassName(studentDTO.getClassName());
        student.setDateOfBirth(studentDTO.getDateOfBirth());
        student.setAddress(studentDTO.getAddress());
        return studentRepository.save(student);
    }
}

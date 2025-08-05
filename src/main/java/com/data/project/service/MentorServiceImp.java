package com.data.project.service;

import com.data.project.model.dto.request.AddMentor;
import com.data.project.model.dto.request.MentorDTO;
import com.data.project.model.entity.Mentor;
import com.data.project.model.entity.Role;
import com.data.project.model.entity.User;
import com.data.project.repository.MentorRepository;
import com.data.project.repository.UserRepository;
import com.data.project.security.exception.CustomValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class MentorServiceImp implements MentorService {
    @Autowired
    private MentorRepository mentorRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Page<?> getAllMentors(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentEmail = authentication.getName();

        User currentUser = userRepository.findByEmail(currentEmail)
                .orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy người dùng đang đăng nhập!"));

        Page<Mentor> mentorPage = mentorRepository.findAll(pageable);

        if (currentUser.getRole() == Role.ADMIN) {
            return mentorPage;
        }

        return mentorPage.map(this::convertToDTO);
    }

    @Override
    public Mentor getMentor(int id, User currentUser) {
        Mentor mentor = mentorRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy giang viên!"));

        Role role = currentUser.getRole();

        if (role == Role.ADMIN){
            return mentor;
        }

        if (role == Role.MENTOR){
            if (mentor.getUser().getId() == currentUser.getId()) {
                return mentor;
            }
            throw new AccessDeniedException("Bạn chỉ có thể xem thông tin của chính mình!");
        }
        throw new AccessDeniedException("Bạn không có quyền truy cập!");
    }

    @Override
    public Mentor addMentor(AddMentor addMentor) {
        Map<String, String> errors = new HashMap<>();

        User user = userRepository.findById(addMentor.getMentorId())
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy user!"));

        if (user.getRole() != Role.MENTOR){
            errors.put("user", "Không tồn tại mentor có id là " + addMentor.getMentorId());
        }

        if (!errors.isEmpty()) {
            throw new CustomValidationException(errors);
        }

        Mentor mentor = Mentor.builder()
                .user(user)
                .department(addMentor.getDepartment())
                .academicRank(addMentor.getAcademicRank())
                .build();
        return mentorRepository.save(mentor);
    }

    @Override
    public Mentor getMentorById(int id) {
        return mentorRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Không tìm thấy mentor!"));
    }

    @Override
    public Mentor updateMentor(int id, AddMentor mentor) {
        Mentor existing = getMentorById(id);
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentEmail = authentication.getName();

        User currentUser = userRepository.findByEmail(currentEmail)
                .orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy người dùng đang đăng nhập!"));

        if (currentUser.getRole() != Role.ADMIN && existing.getUser().getId() != currentUser.getId()) {
            throw new AccessDeniedException("Bạn không có quyền cập nhật sinh viên này!");
        }

        existing.setUser(existing.getUser());
        existing.setDepartment(mentor.getDepartment());
        existing.setAcademicRank(mentor.getAcademicRank());
        return mentorRepository.save(existing);
    }

    private MentorDTO convertToDTO(Mentor mentor) {
        return MentorDTO.builder()
                .id(mentor.getUser().getId())
                .fullName(mentor.getUser().getFullName())
                .email(mentor.getUser().getEmail())
                .department(mentor.getDepartment())
                .build();
    }
}

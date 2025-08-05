package com.data.project.controller;

import com.data.project.model.dto.request.AddMentor;
import com.data.project.model.dto.request.PaginationDTO;
import com.data.project.model.dto.response.APIResponse;
import com.data.project.model.dto.response.PaginationResponse;
import com.data.project.model.entity.Mentor;
import com.data.project.model.entity.Student;
import com.data.project.model.entity.User;
import com.data.project.security.exception.NoDataException;
import com.data.project.service.MentorService;
import com.data.project.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mentors")
public class MentorController {
    @Autowired
    private MentorService mentorService;

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<?> getAllMentors(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        Page<?> mentorPage = mentorService.getAllMentors(page - 1, size);

        if (mentorPage.isEmpty()) {
            throw new NoDataException("Danh sach trống!");
        }

        PaginationDTO pagination = new PaginationDTO(
                mentorPage.getNumber() + 1,
                mentorPage.getSize(),
                mentorPage.getTotalPages(),
                mentorPage.getTotalElements()
        );

        PaginationResponse<?> responseData = new PaginationResponse<>(
                mentorPage.getContent(),
                pagination
        );

        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Lấy danh sách giang viên thành công!",
                responseData
        ), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse<Mentor>> getMentor(
            @PathVariable int id,
            @AuthenticationPrincipal UserDetails userDetails
    ){
        User currentUser = userService.getUserByEmail(userDetails.getUsername());
        Mentor mentor = mentorService.getMentor(id, currentUser);
        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Lấy chi tiết giảng viên thành công!",
                mentor
        ), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<APIResponse<Mentor>> addMentor(@Valid @ModelAttribute AddMentor addMentor){
        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Thao tác thành công!",
                mentorService.addMentor(addMentor)
        ), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<APIResponse<Mentor>> updateMentor(@PathVariable int id, @Valid @ModelAttribute AddMentor mentor){
        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Thao tác thành công!",
                mentorService.updateMentor(id, mentor)
        ), HttpStatus.OK);
    }
}

package com.data.project.controller;

import com.data.project.model.dto.request.PaginationDTO;
import com.data.project.model.dto.request.StudentDTO;
import com.data.project.model.dto.response.APIResponse;
import com.data.project.model.dto.response.PaginationResponse;
import com.data.project.model.entity.Student;
import com.data.project.model.entity.User;
import com.data.project.security.exception.NoDataException;
import com.data.project.service.StudentService;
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
@RequestMapping("/api/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<APIResponse<PaginationResponse<Student>>> getStudentForCurrentUser(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int size,
            @AuthenticationPrincipal UserDetails userDetails
    ){
        User currentUser = userService.getUserByEmail(userDetails.getUsername());
        Page<Student> studentPage = studentService.getStudentForCurrentUser(page - 1, size, currentUser);

        if (studentPage.isEmpty()) {
            throw new NoDataException("Danh sách trống!");
        }

        PaginationDTO pagination = new PaginationDTO(
                studentPage.getNumber() + 1,
                studentPage.getSize(),
                studentPage.getTotalPages(),
                studentPage.getTotalElements()
        );

        PaginationResponse<Student> responseData = new PaginationResponse<>(
                studentPage.getContent(),
                pagination
        );

        return new ResponseEntity<>(new APIResponse<>(true, "Lấy danh sách sinh viên thành công!", responseData), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse<Student>> getStudentById(@PathVariable int id, @AuthenticationPrincipal UserDetails userDetails) {
        User currentUser = userService.getUserByEmail(userDetails.getUsername());
        Student student = studentService.getStudentById(id, currentUser);
        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Lấy chi tiết sinh viên thành công!",
                student
        ), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<APIResponse<Student>> addStudent(@Valid @ModelAttribute StudentDTO studentDTO){
        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Thao tác thành công!",
                studentService.addStudent(studentDTO)
        ), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<APIResponse<Student>> updateStudent(
            @PathVariable int id,
            @Valid @ModelAttribute StudentDTO studentDTO
    ){
        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Thao tác thành công!",
                studentService.update(id, studentDTO)
        ), HttpStatus.OK);
    }
}

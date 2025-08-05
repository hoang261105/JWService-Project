package com.data.project.controller;

import com.data.project.model.dto.request.InternAssignRequest;
import com.data.project.model.dto.request.InternshipAssignmentDTO;
import com.data.project.model.dto.request.PaginationDTO;
import com.data.project.model.dto.request.StatusUpdate;
import com.data.project.model.dto.response.APIResponse;
import com.data.project.model.dto.response.PaginationResponse;
import com.data.project.model.entity.InternshipAssignment;
import com.data.project.model.entity.Role;
import com.data.project.model.entity.User;
import com.data.project.security.exception.NoDataException;
import com.data.project.service.InternAssignService;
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
@RequestMapping("/api/internship-assignments")
public class InternAssignController {
    @Autowired
    private InternAssignService internAssignService;

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<APIResponse<PaginationResponse<InternshipAssignment>>> getInternAssignByRoleAndId(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int size,
            @AuthenticationPrincipal UserDetails userDetails
            ) {
        User currentUser = userService.getUserByEmail(userDetails.getUsername());
        Page<InternshipAssignment> internshipAssignmentPage = internAssignService.getInternAssignByRoleAndId(page - 1, size, currentUser);

        if (internshipAssignmentPage.isEmpty()){
            throw new NoDataException("Danh sách trống!");
        }

        PaginationDTO paginationDTO = new PaginationDTO(
                internshipAssignmentPage.getNumber() + 1,
                internshipAssignmentPage.getSize(),
                internshipAssignmentPage.getTotalPages(),
                internshipAssignmentPage.getTotalElements()
        );

        PaginationResponse<InternshipAssignment> responseData = new PaginationResponse<>(
                internshipAssignmentPage.getContent(),
                paginationDTO
        );

        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Lấy danh sách phân công thực tâp thành công!",
                responseData
        ), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse<InternshipAssignmentDTO>> getInternAssignById(
            @PathVariable int id,
            @AuthenticationPrincipal UserDetails userDetails
            ){
        User user = userService.getUserByEmail(userDetails.getUsername());
        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Lấy chi tiết phân công thực tập thành công!",
                internAssignService.getInternshipAssignmentById(id, user)
        ), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<APIResponse<InternshipAssignment>> addInternAssign(@Valid @ModelAttribute InternAssignRequest internAssignRequest){
        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Thao tác thành công!",
                internAssignService.add(internAssignRequest)
        ), HttpStatus.CREATED);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<APIResponse<InternshipAssignment>> updateStatus(
            @PathVariable Integer id,
            @RequestBody StatusUpdate status
            ){
        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Thao tác thành công!",
                internAssignService.updateStatus(id, status)
        ), HttpStatus.OK);
    }
}

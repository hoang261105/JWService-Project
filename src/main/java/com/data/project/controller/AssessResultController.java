package com.data.project.controller;

import com.data.project.model.dto.request.AssessResultDTO;
import com.data.project.model.dto.request.AssessResultRequest;
import com.data.project.model.dto.request.PaginationDTO;
import com.data.project.model.dto.response.APIResponse;
import com.data.project.model.dto.response.PaginationResponse;
import com.data.project.model.entity.AssessmentResult;
import com.data.project.model.entity.User;
import com.data.project.service.AssessmentResultService;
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
@RequestMapping("/api/assessment-results")
public class AssessResultController {
    @Autowired
    private AssessmentResultService assessmentResultService;

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<APIResponse<PaginationResponse<AssessResultDTO>>> getAllAssessmentResult(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int size,
            @AuthenticationPrincipal UserDetails userDetails
            ) {
        User currentUser = userService.getUserByEmail(userDetails.getUsername());

        Page<AssessResultDTO> assessResultDTOPage = assessmentResultService.getAllAssessmentResult(page - 1, size, currentUser);

        PaginationDTO paginationDTO = new PaginationDTO(
                assessResultDTOPage.getNumber() + 1,
                assessResultDTOPage.getSize(),
                assessResultDTOPage.getTotalPages(),
                assessResultDTOPage.getTotalElements()
        );

        PaginationResponse<AssessResultDTO> paginationResponse = new PaginationResponse<>(
                assessResultDTOPage.getContent(),
                paginationDTO
        );

        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Lấy danh sách thành công!",
                paginationResponse
        ), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<APIResponse<AssessmentResult>> createAssessmentResult(@Valid @ModelAttribute AssessResultRequest assessResultRequest){
        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Thao tác thành công!",
                assessmentResultService.create(assessResultRequest)
        ), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<APIResponse<AssessmentResult>> update(
            @PathVariable int id,
            @ModelAttribute AssessResultRequest assessResultRequest,
            @AuthenticationPrincipal UserDetails userDetails
    ){
        User user = userService.getUserByEmail(userDetails.getUsername());
        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Thao tác thành công!",
                assessmentResultService.update(id, assessResultRequest, user)
        ), HttpStatus.OK);
    }
}

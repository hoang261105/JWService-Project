package com.data.project.controller;

import com.data.project.model.dto.request.AssessRoundDTO;
import com.data.project.model.dto.request.CreateAssessmentRoundRequestDTO;
import com.data.project.model.dto.request.PaginationDTO;
import com.data.project.model.dto.response.APIResponse;
import com.data.project.model.dto.response.PaginationResponse;
import com.data.project.model.entity.AssessmentRound;
import com.data.project.service.AssessRoundService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/assessment-rounds")
public class AssessRoundController {
    @Autowired
    private AssessRoundService assessRoundService;

    @GetMapping
    public ResponseEntity<?> getAllAssessmentRoundById(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(required = false) Integer phaseId
    ) {
        Page<AssessmentRound> assessmentRoundPage = assessRoundService.getAllAssessRoundById(page - 1, size, phaseId);

        PaginationDTO paginationDTO = new PaginationDTO(
                assessmentRoundPage.getNumber() + 1,
                assessmentRoundPage.getSize(),
                assessmentRoundPage.getTotalPages(),
                assessmentRoundPage.getTotalElements()
        );

        PaginationResponse<AssessmentRound> responseData = new PaginationResponse<>(
                assessmentRoundPage.getContent(),
                paginationDTO
        );

        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Lấy danh sách thành công!",
                responseData
        ), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse<AssessmentRound>> getAssessmentRoundById(@PathVariable int id){
        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Lấy chi tiết đợt đánh giá thành công!",
                assessRoundService.getAssessmentRoundById(id)
        ), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> addAssessmentRound(@Valid @RequestBody CreateAssessmentRoundRequestDTO assessmentRoundRequestDTO){
        assessRoundService.createAssessmentRound(assessmentRoundRequestDTO);
        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Thao tác thành công!",
                null
        ), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<APIResponse<AssessmentRound>> updateAssessRound(@PathVariable int id, @Valid @ModelAttribute AssessRoundDTO assessRoundDTO){
        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Thao tác thành công!",
                assessRoundService.update(id, assessRoundDTO)
        ), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAssessRound(@PathVariable int id){
        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Thao tác thành công!",
                assessRoundService.delete(id)
        ), HttpStatus.NO_CONTENT);
    }
}

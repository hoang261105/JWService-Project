package com.data.project.controller;

import com.data.project.model.dto.request.PaginationDTO;
import com.data.project.model.dto.request.RoundCriteriaDTO;
import com.data.project.model.dto.response.APIResponse;
import com.data.project.model.dto.response.PaginationResponse;
import com.data.project.model.entity.RoundCriteria;
import com.data.project.security.exception.NoDataException;
import com.data.project.service.RoundCriteriaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/round-criteria")
public class RoundCriteriaController {
    @Autowired
    private RoundCriteriaService roundCriteriaService;

    @GetMapping
    public ResponseEntity<?> getAllRoundCriteria(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        Page<RoundCriteria> roundCriteriaPage = roundCriteriaService.getAllRoundCriteria(page - 1, size);

        if (roundCriteriaPage.isEmpty()){
            throw new NoDataException("Danh sách trông!");
        }

        PaginationDTO paginationDTO = new PaginationDTO(
                roundCriteriaPage.getNumber() + 1,
                roundCriteriaPage.getSize(),
                roundCriteriaPage.getTotalPages(),
                roundCriteriaPage.getTotalElements()
        );

        PaginationResponse<RoundCriteria> responseData = new PaginationResponse<>(
                roundCriteriaPage.getContent(),
                paginationDTO
        );

        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Lấy danh sách các tiêu chí thành công!",
                responseData
        ), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse<RoundCriteria>> getRoundCriteriaById(@PathVariable int id){
        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Lấy chi tiết tiêu chí thành công!",
                roundCriteriaService.getRoundCriteriaById(id)
        ), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<APIResponse<RoundCriteria>> addRoundCriteria(@Valid @ModelAttribute RoundCriteriaDTO roundCriteriaDTO){
        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Thao tác thành công!",
                roundCriteriaService.add(roundCriteriaDTO)
        ), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<APIResponse<RoundCriteria>> updateRoundCriteria(@PathVariable int id, @Valid @ModelAttribute RoundCriteriaDTO roundCriteriaDTO){
        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Thao tác thành công!",
                roundCriteriaService.update(id, roundCriteriaDTO)
        ), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRoundCriteria(@PathVariable int id){
        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Thao tác thành công!",
                roundCriteriaService.delete(id)
        ), HttpStatus.NO_CONTENT);
    }
}

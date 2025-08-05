package com.data.project.controller;

import com.data.project.model.dto.request.EvalCriteriaDTO;
import com.data.project.model.dto.request.PaginationDTO;
import com.data.project.model.dto.response.APIResponse;
import com.data.project.model.dto.response.PaginationResponse;
import com.data.project.model.entity.EvaluationCriteria;
import com.data.project.security.exception.NoDataException;
import com.data.project.service.EvalCriteriaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/evaluation-criteria")
public class EvalCriteriaController {
    @Autowired
    private EvalCriteriaService evalCriteriaService;

    @GetMapping
    public ResponseEntity<?> getAllCriteria(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        Page<EvaluationCriteria> pageCriteria = evalCriteriaService.getAllCriteria(page - 1, size);

        if (pageCriteria.isEmpty()) {
            throw new NoDataException("Danh sách trống!");
        }

        PaginationDTO paginationDTO = new PaginationDTO(
                pageCriteria.getNumber() + 1,
                pageCriteria.getSize(),
                pageCriteria.getTotalPages(),
                pageCriteria.getTotalElements()
        );

        PaginationResponse<EvaluationCriteria> responseData = new PaginationResponse<>(
                pageCriteria.getContent(),
                paginationDTO
        );

        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Lấy danh sách tiêu chí đánh giá thành công!",
                responseData
        ), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse<EvaluationCriteria>> getEvaluationCriteriaById(@PathVariable Integer id) {
        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Lấy chi tiêt tiêu chí đánh giá thành công!",
                evalCriteriaService.getEvaluationCriteriaById(id)
        ), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<APIResponse<EvaluationCriteria>> addEvalCriteria(@Valid @ModelAttribute EvalCriteriaDTO evalCriteriaDTO){
        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Thao tác thành công!",
                evalCriteriaService.add(evalCriteriaDTO)
        ), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<APIResponse<EvaluationCriteria>> updateEvalCriteria(@PathVariable int id, @Valid @ModelAttribute EvalCriteriaDTO evalCriteriaDTO){
        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Thao tác thành công!",
                evalCriteriaService.update(id, evalCriteriaDTO)
        ), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEvalCriteria(@PathVariable int id){
        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Thao tác thành công!",
                evalCriteriaService.delete(id)
        ), HttpStatus.NO_CONTENT);
    }
}

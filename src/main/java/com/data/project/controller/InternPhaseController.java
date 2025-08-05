package com.data.project.controller;

import com.data.project.model.dto.request.InternPhaseDTO;
import com.data.project.model.dto.request.PaginationDTO;
import com.data.project.model.dto.response.APIResponse;
import com.data.project.model.dto.response.PaginationResponse;
import com.data.project.model.entity.InternshipPhase;
import com.data.project.security.exception.NoDataException;
import com.data.project.service.InternPhaseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/internship-phases")
public class InternPhaseController {
    @Autowired
    private InternPhaseService internPhaseService;

    @GetMapping
    public ResponseEntity<?> getAllInternPhases(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        Page<InternshipPhase> internshipPhasesPage = internPhaseService.getAllInternPhases(page - 1, size);

        if (internshipPhasesPage.isEmpty()) {
            throw new NoDataException("Danh sách trống!");
        }

        PaginationDTO paginationDTO = new PaginationDTO(
                internshipPhasesPage.getNumber() + 1,
                internshipPhasesPage.getSize(),
                internshipPhasesPage.getTotalPages(),
                internshipPhasesPage.getTotalElements()
        );

        PaginationResponse<InternshipPhase> responseData = new PaginationResponse<>(
                internshipPhasesPage.getContent(),
                paginationDTO
        );

        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Lấy danh sách thành công!",
                responseData
        ), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse<InternshipPhase>> getInternPhaseById(@PathVariable int id) {
        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Lấy chi tiết giai đoạn thực tập thành công!",
                internPhaseService.getInternPhaseById(id)
        ), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<APIResponse<InternshipPhase>> addInternPhase(@Valid @ModelAttribute InternPhaseDTO internPhaseDTO){
        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Thao tác thành công!",
                internPhaseService.add(internPhaseDTO)
        ), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<APIResponse<InternshipPhase>> updateInternPhase(@PathVariable int id, @Valid @ModelAttribute InternPhaseDTO internPhaseDTO){
        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Thao tác thành công!",
                internPhaseService.update(id, internPhaseDTO)
        ), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id){
        return new ResponseEntity<>(new APIResponse<>(
                true,
                "Thao tác thành công!",
                internPhaseService.delete(id)
        ), HttpStatus.NO_CONTENT);
    }
}

package com.data.project.service;

import com.data.project.model.dto.request.InternPhaseDTO;
import com.data.project.model.entity.InternshipPhase;
import com.data.project.repository.InternPhaseRepository;
import com.data.project.security.exception.CustomValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class InternPhaseServiceImp implements InternPhaseService {
    @Autowired
    private InternPhaseRepository internPhaseRepository;

    @Override
    public Page<InternshipPhase> getAllInternPhases(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return internPhaseRepository.findAll(pageable);
    }

    @Override
    public InternshipPhase getInternPhaseById(int id) {
        return internPhaseRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Không tìm thấy giai đoạn thực tập!"));
    }

    @Override
    public InternshipPhase add(InternPhaseDTO internPhaseDTO) {
        Map<String, String> errors = new HashMap<>();

        if (internPhaseRepository.existsByPhaseName(internPhaseDTO.getPhaseName())) {
            errors.put("phaseName", "Tên giai đoạn thực tập đã tồn tại!");
        }

        if (internPhaseDTO.getStartDate().isAfter(internPhaseDTO.getEndDate())) {
            errors.put("errorDate", "Ngày bắt đầu phải nhỏ hơn ngày kết thúc!");
        }

        if (!errors.isEmpty()) {
            throw new CustomValidationException(errors);
        }

        InternshipPhase internshipPhase = InternshipPhase.builder()
                .phaseName(internPhaseDTO.getPhaseName())
                .startDate(internPhaseDTO.getStartDate())
                .endDate(internPhaseDTO.getEndDate())
                .description(internPhaseDTO.getDescription())
                .build();
        return internPhaseRepository.save(internshipPhase);
    }

    @Override
    public InternshipPhase update(int id, InternPhaseDTO internPhaseDTO) {
        InternshipPhase internshipPhase = getInternPhaseById(id);
        Map<String, String> errors = new HashMap<>();

        if (!internshipPhase.getPhaseName().equals(internPhaseDTO.getPhaseName())
             && internPhaseRepository.existsByPhaseName(internPhaseDTO.getPhaseName())) {
            errors.put("phaseName", "Tên giai đoạn thực tập đã tồn tại!");
        }

        if (!errors.isEmpty()) {
            throw new CustomValidationException(errors);
        }

        internshipPhase.setPhaseName(internPhaseDTO.getPhaseName());
        internshipPhase.setStartDate(internPhaseDTO.getStartDate());
        internshipPhase.setEndDate(internPhaseDTO.getEndDate());
        internshipPhase.setDescription(internPhaseDTO.getDescription());
        return internPhaseRepository.save(internshipPhase);
    }

    @Override
    public boolean delete(int id) {
        InternshipPhase internshipPhase = getInternPhaseById(id);
        internPhaseRepository.delete(internshipPhase);
        return true;
    }
}

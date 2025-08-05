package com.data.project.model.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateAssessmentRoundRequestDTO {
    @NotNull(message = "Vui lòng nhập id giai đoạn thực tập!")
    private Integer phaseId;

    @NotBlank(message = "Tên đợt đánh giá không đuợc để trống!")
    private String roundName;

    @NotNull(message = "Vui lòng nhập ngày bắt đầu!")
    @Future(message = "Ngày bắt đầu phải lớn hơn ngày hiện tại!")
    private LocalDate startDate;

    @NotNull(message = "Vui lòng nhập ngày kết thúc!")
    @Future(message = "Ngày kết thúc phải lớn hơn ngày hiện tại!")
    private LocalDate endDate;
    private String description;
    private List<CriterionWeightDTO> criterias;
}

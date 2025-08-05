package com.data.project.model.dto.request;

import jakarta.persistence.Column;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class EvalCriteriaDTO {
    @NotBlank(message = "Tên tiêu chí không được để trống!")
    private String criterionName;

    private String description;

    @NotNull(message = "Vui lòng nhập điểm!")
    @Min(value = 0, message = "Điểm phải lớn hơn 0!")
    private BigDecimal maxScore;
}

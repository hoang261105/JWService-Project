package com.data.project.model.dto.request;

import com.data.project.model.entity.EvaluationCriteria;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class RoundCriteriaDTO {
    @NotNull(message = "Vui lòng nhập id đợt đánh giá!")
    private Integer assessRoundId;

    @NotNull(message = "Vui lòng nhập id tiêu chí đánh giá!")
    private Integer criterionId;

    @NotNull(message = "Vui lòng nhập trọng số!")
    @Min(value = 0, message = "Trọng số phải lớn hơn 0!")
    private BigDecimal weight;
}

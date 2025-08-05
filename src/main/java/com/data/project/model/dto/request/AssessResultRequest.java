package com.data.project.model.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class AssessResultRequest {
    @NotNull(message = "Vui lòng nhập id phân công thực tập!")
    private Integer assignmentId;

    @NotNull(message = "Vui lòng nhập id đợt đánh giá!")
    private Integer roundId;

    @NotNull(message = "Vui lòng nhập id tiêu chí đánh giá!")
    private Integer criterionId;

    @NotNull(message = "Vui lòng nhập điểm!")
    @Min(value = 0, message = "Điểm phải lớn hơn 0!")
    private BigDecimal score;

    private String comments;

    @NotNull(message = "Vui lòng nhập id giảng viên!")
    private Integer mentorId;
}

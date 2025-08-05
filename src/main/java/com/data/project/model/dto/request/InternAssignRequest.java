package com.data.project.model.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InternAssignRequest {
    @NotNull(message = "Vui lòng nhập id sinh viên!")
    private Integer studentId;

    @NotNull(message = "Vui lòng nhập id giảng viên!")
    private Integer mentorId;

    @NotNull(message = "Vui lòng nhập id giai đoạn thực tập!")
    private Integer phaseId;
}

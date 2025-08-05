package com.data.project.model.dto.request;

import jakarta.persistence.Column;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class InternPhaseDTO {
    @NotBlank(message = "Tên giai đoạn thực tập không được để trống!")
    @Size(max = 100, message = "Tên giai đoạn thực tập không được quá 100 ký tự!")
    private String phaseName;

    @NotNull(message = "Vui lòng nhập ngày bắt đầu!")
    @Future(message = "Ngày bắt đầu phải lớn hơn ngày hiện tại")
    private LocalDate startDate;

    @NotNull(message = "Vui lòng nhập ngày kết thúc!")
    @Future(message = "Ngày kết thúc phải lớn hơn ngày hiện tại")
    private LocalDate endDate;

    private String description;
}

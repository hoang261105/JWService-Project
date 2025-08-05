package com.data.project.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddMentor {
    @NotNull(message = "Vui lòng nhập id giảng viên")
    private Integer mentorId;

    @NotBlank(message = "Tên bộ môn không được để trống!")
    @Size(max = 100, message = "Tên bộ môn không được quá 100 ký tự!")
    private String department;

    @NotBlank(message = "Tên học hàm không được để trống!")
    @Size(max = 50, message = "Tên học hàm không được quá 50 ký tự!")
    private String academicRank;
}

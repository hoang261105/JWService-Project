package com.data.project.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentDTO {
    @NotNull(message = "Vui lòng nhập id sinh viên!")
    private Integer studentId;

    @NotBlank(message = "Vui lòng nhập mã sinh viên!")
    @Size(max = 20, message = "Mã sinh viên không được quá 20 ký tự!")
    private String studentCode;

    @NotBlank(message = "Vui lòng nhập ngành học!")
    @Size(max = 100, message = "Ngành học không đuơc quá 100 ký tự!")
    private String major;

    @NotBlank(message = "Vui lòng nhập lớp học!")
    @Size(max = 50, message = "Tên lớp học không được quá 50 ký tự!")
    private String className;

    @NotNull(message = "Vui lòng nhâp ngày sinh!")
    @Past(message = "Ngày sinh không được lớn hơn ngày hiện tại!")
    private LocalDate dateOfBirth;

    private String address;
}

package com.data.project.model.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class UserRegister {
    @NotBlank(message = "Tên người dùng không được để trống!")
    @Size(max = 50, message = "Tên người dùng không được quá 50 ký tự!")
    private String userName;

    @NotBlank(message = "Mật khẩu không được để trống!")
    private String passwordHash;

    @NotBlank(message = "Họ và tên không được để trống!")
    @Size(max = 100, message = "Họ và tên không được quá 100 ký tự!")
    private String fullName;

    @NotBlank(message = "Email không đươc để trống!")
    @Pattern(regexp = "^[a-zA-Z0-9._]+@[a-zA-Z0-9]+\\.[a-zA-Z]{2,6}$", message = "Email không đúng định dạng!")
    @Size(max = 100, message = "Email không được quá 100 ký tự!")
    private String email;

    @NotBlank(message = "Số điện thoại không được để trống!")
    @Pattern(regexp = "^(0([35789])\\d{8}|\\+84([35789])\\d{8})$", message = "Số điện thoại không hơp lệ!")
    private String phone;
}

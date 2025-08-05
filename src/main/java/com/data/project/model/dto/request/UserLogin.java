package com.data.project.model.dto.request;

import lombok.Data;

@Data
public class UserLogin {
    private String email;
    private String password;
}

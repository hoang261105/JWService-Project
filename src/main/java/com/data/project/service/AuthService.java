package com.data.project.service;

import com.data.project.model.dto.request.UserLogin;
import com.data.project.model.dto.request.UserRegister;
import com.data.project.model.dto.response.JWTResponse;
import com.data.project.model.entity.User;

public interface AuthService {
    User register(UserRegister userRegister);

    JWTResponse login(UserLogin userLogin);

    User getCurrentUser(String email);
}

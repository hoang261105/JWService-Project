package com.data.project.controller;

import com.data.project.model.dto.request.UserLogin;
import com.data.project.model.dto.request.UserRegister;
import com.data.project.model.dto.response.APIResponse;
import com.data.project.model.dto.response.JWTResponse;
import com.data.project.model.entity.User;
import com.data.project.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<APIResponse<User>> register(@Valid @ModelAttribute UserRegister userRegister) {
        return new ResponseEntity<>(new APIResponse<>(true, "Thao tác thành công!", authService.register(userRegister)), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<APIResponse<JWTResponse>> login(@RequestBody UserLogin userLogin){
        JWTResponse user = authService.login(userLogin);
        if (user != null){
            return new ResponseEntity<>(new APIResponse<>(true, "Thao tác thành công!", authService.login(userLogin)), HttpStatus.OK);
        } else{
            return new ResponseEntity<>(new APIResponse<>(false, "Email hoặc mật khẩu không đúng!!", null), HttpStatus.OK);
        }
    }

    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(Authentication authentication){
        User user = authService.getCurrentUser(authentication.getName());
        return new ResponseEntity<>(new APIResponse<>(true, "Thao tác thành công!", user), HttpStatus.OK);
    }
}

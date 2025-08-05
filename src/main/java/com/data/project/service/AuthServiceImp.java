package com.data.project.service;

import com.data.project.model.dto.request.UserLogin;
import com.data.project.model.dto.request.UserRegister;
import com.data.project.model.dto.response.JWTResponse;
import com.data.project.model.entity.Role;
import com.data.project.model.entity.User;
import com.data.project.repository.UserRepository;
import com.data.project.security.exception.CustomValidationException;
import com.data.project.security.jwt.JWTProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class AuthServiceImp implements AuthService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JWTProvider jwtProvider;

    @Override
    public User register(UserRegister userRegister) {
        Map<String, String> errors = new HashMap<>();

        if (userRepository.existsByEmail(userRegister.getEmail())) {
            errors.put("email", "Email đã tồn tại!");
        }

        if (userRepository.existsByUserName(userRegister.getUserName())) {
            errors.put("userName", "Tên người dùng đã tồn tại!");
        }

        if (userRepository.existsByPhoneNumber(userRegister.getPhone())){
            errors.put("phoneNumber", "Số điện thoại đã tồn tại!");
        }

        if (!errors.isEmpty()) {
            throw new CustomValidationException(errors);
        }

        User user = User.builder()
                .userName(userRegister.getUserName())
                .passwordHash(passwordEncoder.encode(userRegister.getPasswordHash()))
                .email(userRegister.getEmail())
                .fullName(userRegister.getFullName())
                .phoneNumber(userRegister.getPhone())
                .role(Role.STUDENT)
                .isActive(true)
                .build();
        return userRepository.save(user);
    }

    @Override
    public JWTResponse login(UserLogin userLogin) {
        Map<String, String> errors = new HashMap<>();
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            userLogin.getEmail(),
                            userLogin.getPassword()
                    )
            );

            String accessToken = jwtProvider.generateToken(authentication.getName());
            String refreshToken = UUID.randomUUID().toString();

            User user = userRepository.findByEmail(userLogin.getEmail())
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng!"));

            if (!user.isActive()){
                errors.put("error", "Tài khoản bị vô hiệu hóa!");
            }

            if (!errors.isEmpty()) {
                throw new CustomValidationException(errors);
            }

            return new JWTResponse(
                    user.getEmail(),
                    authentication.getAuthorities(),
                    accessToken,
                    refreshToken
            );
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public User getCurrentUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy user"));
    }
}

package com.data.project.service;

import com.data.project.model.dto.request.UserRegister;
import com.data.project.model.entity.Role;
import com.data.project.model.entity.User;
import com.data.project.repository.UserRepository;
import com.data.project.security.exception.CustomValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class UserServiceImp implements UserService{
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Page<User> getUsersByRole(int page, int size, Role role) {
        Pageable pageable = PageRequest.of(page, size);

        if (role == null){
            return userRepository.findAll(pageable);
        }
        return userRepository.getUsersByRole(role, pageable);
    }

    @Override
    public User getUserById(int id) {
        return userRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Không tìm thây người dùng!"));
    }

    @Override
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email).orElseThrow(() -> new NoSuchElementException("Không tìm thây người dùng!"));
    }

    @Override
    public User addUser(UserRegister userRegister) {
        Map<String, String> errors = new HashMap<>();

        if (userRepository.existsByEmail(userRegister.getEmail())) {
            errors.put("email", "Email đã tồn tại!");
        }

        if (userRepository.existsByUserName(userRegister.getUserName())) {
            errors.put("userName", "Tên người dùng đã tồn tại!");
        }

        if (!errors.isEmpty()) {
            throw new CustomValidationException(errors);
        }

        User user = User.builder()
                .userName(userRegister.getUserName())
                .passwordHash(passwordEncoder.encode(userRegister.getPasswordHash()))
                .email(userRegister.getEmail())
                .fullName(userRegister.getFullName())
                .role(Role.STUDENT)
                .isActive(true)
                .build();
        return userRepository.save(user);
    }

    @Override
    public User updateUser(int id, UserRegister userRegister) {
        Map<String, String> errors = new HashMap<>();
        User existing = getUserById(id);

        if (!existing.getEmail().equals(userRegister.getEmail()) &&
                userRepository.existsByEmail(userRegister.getEmail())) {
            errors.put("email", "Email đã tồn tại!");
        }

        if (!existing.getUserName().equals(userRegister.getUserName()) &&
                userRepository.existsByUserName(userRegister.getUserName())) {
            errors.put("userName", "Tên người dùng đã tồn tại!");
        }

        if (!errors.isEmpty()) {
            throw new CustomValidationException(errors);
        }

        existing.setUserName(userRegister.getUserName());
        existing.setPasswordHash(passwordEncoder.encode(userRegister.getPasswordHash()));
        existing.setEmail(userRegister.getEmail());
        existing.setFullName(userRegister.getFullName());
        return userRepository.save(existing);
    }

    @Override
    public User updateActive(int id) {
        User existing = getUserById(id);
        existing.setActive(!existing.isActive());
        return userRepository.save(existing);
    }

    @Override
    public User updateRole(int id, Role role) {
        User existing = getUserById(id);
        existing.setRole(role);
        return userRepository.save(existing);
    }

    @Override
    public boolean deleteUser(int id) {
        User existing = getUserById(id);
        userRepository.delete(existing);
        return true;
    }
}

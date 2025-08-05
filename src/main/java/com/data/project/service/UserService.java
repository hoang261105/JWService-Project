package com.data.project.service;

import com.data.project.model.dto.request.UserRegister;
import com.data.project.model.entity.Role;
import com.data.project.model.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {
    Page<User> getUsersByRole(int page, int size, Role role);

    User getUserById(int id);

    User getUserByEmail(String email);

    User addUser(UserRegister userRegister);

    User updateUser(int id, UserRegister userRegister);

    User updateActive(int id);

    User updateRole(int id, Role role);

    boolean deleteUser(int id);
}

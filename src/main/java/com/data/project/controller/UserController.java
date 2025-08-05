package com.data.project.controller;

import com.data.project.model.dto.request.PaginationDTO;
import com.data.project.model.dto.request.RoleUpdate;
import com.data.project.model.dto.request.UserRegister;
import com.data.project.model.dto.response.APIResponse;
import com.data.project.model.dto.response.PaginationResponse;
import com.data.project.model.entity.Role;
import com.data.project.model.entity.User;
import com.data.project.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<APIResponse<PaginationResponse<User>>> getUsersByRole(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(required = false) Role role
            ) {
        Page<User> userPage = userService.getUsersByRole(page - 1, size, role);

        PaginationDTO pagination = new PaginationDTO(
                userPage.getNumber() + 1,
                userPage.getSize(),
                userPage.getTotalPages(),
                userPage.getTotalElements()
        );

        PaginationResponse<User> responseData = new PaginationResponse<>(
                userPage.getContent(),
                pagination
        );

        APIResponse<PaginationResponse<User>> response = new APIResponse<>(
                true,
                "Lấy danh sách thành công",
                responseData,
                null,
                LocalDateTime.now()
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse<User>> getUserById(@PathVariable int id) {
        User user = userService.getUserById(id);
        return new ResponseEntity<>(new APIResponse<>(true, "Thao tác thành công!", user), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<APIResponse<User>> createUser(@Valid @ModelAttribute UserRegister userRegister) {
        return new ResponseEntity<>(new APIResponse<>(true, "Thao tác thành công!", userService.addUser(userRegister)), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<APIResponse<User>> updateUser(@PathVariable int id, @Valid @ModelAttribute UserRegister userRegister) {
        return new ResponseEntity<>(new APIResponse<>(true, "Thao tác thành công!", userService.updateUser(id, userRegister)), HttpStatus.OK);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<APIResponse<User>> updateActive(@PathVariable int id){
        return new ResponseEntity<>(new APIResponse<>(true, "Thao tác thành công!", userService.updateActive(id)), HttpStatus.OK);
    }

    @PutMapping("/{id}/role")
    public ResponseEntity<APIResponse<User>> updateRole(@PathVariable int id, @RequestBody RoleUpdate roleUpdate){
        return new ResponseEntity<>(new APIResponse<>(true, "Thao tác thành công!", userService.updateRole(id, roleUpdate.getRole())), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable int id) {
        return new ResponseEntity<>(new APIResponse<>(true, "Thao tác thành công!", userService.deleteUser(id)), HttpStatus.NO_CONTENT);
    }
}

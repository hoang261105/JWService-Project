package com.data.project.service;

import com.data.project.model.dto.request.StudentDTO;
import com.data.project.model.entity.Student;
import com.data.project.model.entity.User;
import org.springframework.data.domain.Page;

public interface StudentService {
    Page<Student> getStudentForCurrentUser(int page, int size, User currentUser);
    Student getStudentById(int id, User currentUser);
    Student addStudent(StudentDTO studentDTO);
    Student getCurrentStudent(int id);
    Student update(int id, StudentDTO studentDTO);
}

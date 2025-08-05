package com.data.project.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Table(name = "students")
public class Student {
    @Id
    @Column(name = "student_id")
    private int studentId;

    @OneToOne
    @MapsId
    @JoinColumn(name = "student_id", referencedColumnName = "user_id")
    private User user;

    @Column(length = 20, nullable = false, unique = true)
    private String studentCode;

    @Column(length = 100, nullable = false)
    private String major;

    @Column(length = 50, nullable = false)
    private String className;

    @Column(nullable = false)
    private LocalDate dateOfBirth;

    private String address;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}

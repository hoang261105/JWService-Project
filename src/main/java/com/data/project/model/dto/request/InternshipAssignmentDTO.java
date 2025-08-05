package com.data.project.model.dto.request;

import com.data.project.model.entity.AssignmentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InternshipAssignmentDTO {
    private Integer assignmentId;

    private String mentorName;

    private String studentName;

    private String phaseName;

    private AssignmentStatus status;

    private LocalDateTime assignedDate;
}

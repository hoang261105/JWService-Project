package com.data.project.model.dto.request;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MentorDTO {
    private int id;
    private String fullName;
    private String email;
    private String department;
}

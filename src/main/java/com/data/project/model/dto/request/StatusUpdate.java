package com.data.project.model.dto.request;

import com.data.project.model.entity.AssignmentStatus;
import com.data.project.model.entity.Role;
import lombok.Data;

@Data
public class StatusUpdate {
    private AssignmentStatus status;
}

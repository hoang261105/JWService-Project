package com.data.project.service;

import com.data.project.model.dto.request.InternAssignRequest;
import com.data.project.model.dto.request.InternshipAssignmentDTO;
import com.data.project.model.dto.request.StatusUpdate;
import com.data.project.model.entity.AssignmentStatus;
import com.data.project.model.entity.InternshipAssignment;
import com.data.project.model.entity.Role;
import com.data.project.model.entity.User;
import org.springframework.data.domain.Page;

public interface InternAssignService {
    Page<InternshipAssignment> getInternAssignByRoleAndId(int page, int size, User currentUser);

    InternshipAssignmentDTO getInternshipAssignmentById(int id, User currentUser);

    InternshipAssignment add(InternAssignRequest internAssignRequest);

    InternshipAssignment updateStatus(int id, StatusUpdate statusUpdate);
}

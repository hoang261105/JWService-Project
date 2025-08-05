package com.data.project.service;

import com.data.project.model.dto.request.AddMentor;
import com.data.project.model.dto.request.MentorDTO;
import com.data.project.model.entity.Mentor;
import com.data.project.model.entity.User;
import org.springframework.data.domain.Page;

public interface MentorService {
    Page<?> getAllMentors(int page, int size);

    Mentor getMentor(int id, User currentUser);

    Mentor addMentor(AddMentor addMentor);

    Mentor getMentorById(int id);
    Mentor updateMentor(int id, AddMentor updateMentor);
}

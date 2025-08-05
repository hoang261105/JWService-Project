package com.data.project.model.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AssessResultDTO {
    private Integer resultId;
    private Integer assignmentId;
    private Integer roundId;
    private String roundName;
    private Integer criterionId;
    private String criterionName;
    private BigDecimal score;
    private String comments;
    private Integer mentorId;
    private String mentorName;
    private LocalDateTime evaluationDate;
}

package com.charanjeri.practice.CollegeManagementSystem.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AdmissionResponseDto {
    private Long id;
    private String studentName;
    private Integer fees;
}

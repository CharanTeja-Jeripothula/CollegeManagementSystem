package com.charanjeri.practice.CollegeManagementSystem.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SubjectResponseDto {
    private Long id;
    private String title;
    private String professorName;
    private List<String> students;
}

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
public class ProfessorResponseDto {
    private Long id;
    private String title;
    private List<String> subjects;
    private List<String> students;
}

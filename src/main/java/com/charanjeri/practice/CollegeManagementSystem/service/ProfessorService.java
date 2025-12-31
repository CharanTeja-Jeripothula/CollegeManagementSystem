package com.charanjeri.practice.CollegeManagementSystem.service;

import com.charanjeri.practice.CollegeManagementSystem.dto.ProfessorRequestDto;
import com.charanjeri.practice.CollegeManagementSystem.dto.ProfessorResponseDto;

import java.util.List;

public interface ProfessorService {
    ProfessorResponseDto createProfessor(ProfessorRequestDto professor);

    ProfessorResponseDto getProfessorById(Long id);

    List<ProfessorResponseDto> getAllProfessors();

    Boolean deleteProfessor(Long id);

    ProfessorResponseDto getProfessorByIdWithStudents(Long id);
}

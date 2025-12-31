package com.charanjeri.practice.CollegeManagementSystem.service;

import com.charanjeri.practice.CollegeManagementSystem.dto.SubjectResponseDto;

import java.util.List;

public interface SubjectService {
    SubjectResponseDto createSubject(String subjectName, Long professorId);

    List<SubjectResponseDto> getAllSubjects();

    SubjectResponseDto getSubjectByIdWithStudents(Long id);
}

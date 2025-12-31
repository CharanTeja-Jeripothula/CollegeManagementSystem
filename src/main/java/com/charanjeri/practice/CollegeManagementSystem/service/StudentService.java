package com.charanjeri.practice.CollegeManagementSystem.service;

import com.charanjeri.practice.CollegeManagementSystem.dto.StudentRequestDto;
import com.charanjeri.practice.CollegeManagementSystem.dto.StudentResponseDto;

import java.util.List;

public interface StudentService {
    StudentResponseDto createStudent(StudentRequestDto studentRequestDto);

    StudentResponseDto getStudentById(Long id);

    List<StudentResponseDto> getAllStudents();

    Boolean studentLearnSubject(Long studentId, Long subjectId);

    Boolean deleteStudent(Long id);
}

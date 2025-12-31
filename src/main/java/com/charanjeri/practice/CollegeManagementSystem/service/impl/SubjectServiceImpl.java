package com.charanjeri.practice.CollegeManagementSystem.service.impl;

import com.charanjeri.practice.CollegeManagementSystem.dto.SubjectResponseDto;
import com.charanjeri.practice.CollegeManagementSystem.entity.Professor;
import com.charanjeri.practice.CollegeManagementSystem.entity.Subject;
import com.charanjeri.practice.CollegeManagementSystem.repository.ProfessorRepository;
import com.charanjeri.practice.CollegeManagementSystem.repository.SubjectRepository;
import com.charanjeri.practice.CollegeManagementSystem.service.SubjectService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SubjectServiceImpl implements SubjectService {
    private final SubjectRepository subjectRepository;
    private final ProfessorRepository professorRepository;

    @Override
    @Transactional
    public SubjectResponseDto createSubject(String subjectName, Long professorId) {
        Professor professor= professorRepository.findById(professorId)
                .orElseThrow(()-> new NoSuchElementException("professor not found with id: " + professorId));
        Subject subject = Subject.builder()
                .title(subjectName)
                .professor(professor)
                .build();
        professor.getSubjects().add(subject);
        Subject savedSubject = subjectRepository.save(subject);
        return SubjectResponseDto.builder()
                .id(savedSubject.getId())
                .title(savedSubject.getTitle())
                .professorName(savedSubject.getProfessor().getTitle())
                .build();
    }

    @Override
    public List<SubjectResponseDto> getAllSubjects() {
        List<Subject> subjects = subjectRepository.findAll();
        return subjects.stream()
                .map(subject -> SubjectResponseDto.builder()
                        .id(subject.getId())
                        .title(subject.getTitle())
                        .professorName(subject.getProfessor().getTitle())
                        .build())
                .collect(Collectors.toList());
    }

    @Override
    public SubjectResponseDto getSubjectByIdWithStudents(Long id) {
        Subject subject = subjectRepository.findByIdWithSubject(id)
                .orElseThrow(() -> new NoSuchElementException("Subject not found with id: " + id));
        return SubjectResponseDto.builder()
                .id(subject.getId())
                .title(subject.getTitle())
                .professorName(subject.getProfessor().getTitle())
                .students(subject.getStudents().stream()
                        .map(student -> student.getName())
                        .collect(Collectors.toList()))
                .build();
    }

}

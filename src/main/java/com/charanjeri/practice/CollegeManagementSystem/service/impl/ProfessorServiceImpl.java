package com.charanjeri.practice.CollegeManagementSystem.service.impl;

import com.charanjeri.practice.CollegeManagementSystem.dto.ProfessorRequestDto;
import com.charanjeri.practice.CollegeManagementSystem.dto.ProfessorResponseDto;
import com.charanjeri.practice.CollegeManagementSystem.entity.Professor;
import com.charanjeri.practice.CollegeManagementSystem.entity.Student;
import com.charanjeri.practice.CollegeManagementSystem.entity.Subject;
import com.charanjeri.practice.CollegeManagementSystem.repository.ProfessorRepository;
import com.charanjeri.practice.CollegeManagementSystem.service.ProfessorService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProfessorServiceImpl implements ProfessorService {
    private final ProfessorRepository professorRepository;
    private final ModelMapper mapper;

    @Override
    public ProfessorResponseDto createProfessor(ProfessorRequestDto profRequest) {
        Professor professor = Professor.builder()
                .title(profRequest.getTitle())
                .build();
        List<Subject> subjects = new ArrayList<>();
        if(profRequest.getSubjects()!=null){
           subjects = profRequest.getSubjects().stream()
                    .map(subjectTitle -> Subject.builder()
                                            .title(subjectTitle)
                                            .professor(professor)
                                            .build())
                    .collect(Collectors.toList());
        }
        professor.setSubjects(subjects);
        Professor savedProfessor = professorRepository.save(professor);
        return ProfessorResponseDto.builder()
                .id(savedProfessor.getId())
                .title(savedProfessor.getTitle())
                .subjects(savedProfessor.getSubjects().stream()
                            .map(Subject::getTitle)
                            .collect(Collectors.toList()))
                .build();
    }

    @Override
    public ProfessorResponseDto getProfessorById(Long id) {
        Professor professor = professorRepository.findByIdWithSubjects(id)
                .orElseThrow(() -> new NoSuchElementException("Professor not found with id: " + id));
        return ProfessorResponseDto.builder()
                .id(professor.getId())
                .title(professor.getTitle())
                .subjects(professor.getSubjects().stream()
                            .map(subject -> subject.getTitle())
                            .collect(Collectors.toList()))
                .build();
    }

    @Override
    public List<ProfessorResponseDto> getAllProfessors() {
        List<Professor> professors = professorRepository.findAll();
        return professors.stream()
                .map(professor -> ProfessorResponseDto.builder()
                                                .id(professor.getId())
                                                .title(professor.getTitle())
                                                .subjects(professor.getSubjects().stream()
                                                                    .map(Subject::getTitle)
                                                                    .collect(Collectors.toList()))
                                                .build())
                .collect(Collectors.toList());
    }

    @Override
    public Boolean deleteProfessor(Long id) {
        if(professorRepository.existsById(id)){
            professorRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public ProfessorResponseDto getProfessorByIdWithStudents(Long id) {
        boolean exists = professorRepository.existsById(id);
        if (!exists) {
            throw new NoSuchElementException("Professor not found with id: " + id);
        }
        Professor professor = professorRepository.findByIdWithStudents(id);

        return ProfessorResponseDto.builder()
                .id(professor.getId())
                .title(professor.getTitle())
                .subjects(professor.getSubjects().stream()
                        .map(Subject::getTitle)
                        .collect(Collectors.toList()))
                .students(professor.getStudents().stream()
                        .map(Student::getName)
                        .collect(Collectors.toList()))
                .build();


    }
}

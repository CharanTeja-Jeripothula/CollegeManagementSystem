package com.charanjeri.practice.CollegeManagementSystem.controller;

import com.charanjeri.practice.CollegeManagementSystem.dto.SubjectResponseDto;
import com.charanjeri.practice.CollegeManagementSystem.service.SubjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/subject")
public class SubjectController {

    private final SubjectService subjectService;

    @PostMapping("/create")
    public ResponseEntity<SubjectResponseDto> createSubject(@RequestParam(name = "title") String subjectName, @RequestParam(name = "professorId") Long professorId) {
        SubjectResponseDto subjectResponseDto = subjectService.createSubject(subjectName, professorId);
        return ResponseEntity.status(HttpStatus.CREATED).body(subjectResponseDto);
    }

    @GetMapping
    public ResponseEntity<List<SubjectResponseDto>> getAllSubjects(){
        List<SubjectResponseDto> subjects = subjectService.getAllSubjects();
        return ResponseEntity.ok(subjects);
    }

    // delete subject
    // get all the students of a subject
    @GetMapping("/{id}/students")
    public ResponseEntity<SubjectResponseDto> getSubjectWithStudents(@PathVariable Long id){
        SubjectResponseDto subjectResponseDto = subjectService.getSubjectByIdWithStudents(id);
        return ResponseEntity.ok(subjectResponseDto);
    }

}

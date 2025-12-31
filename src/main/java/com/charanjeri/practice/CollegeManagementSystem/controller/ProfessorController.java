package com.charanjeri.practice.CollegeManagementSystem.controller;

import com.charanjeri.practice.CollegeManagementSystem.dto.ProfessorRequestDto;
import com.charanjeri.practice.CollegeManagementSystem.dto.ProfessorResponseDto;
import com.charanjeri.practice.CollegeManagementSystem.service.ProfessorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/professor")
public class ProfessorController {

    private final ProfessorService professorService;


    @PostMapping("/create")
    public ResponseEntity<ProfessorResponseDto> createProfessor(@RequestBody ProfessorRequestDto professor) {
        ProfessorResponseDto profess = professorService.createProfessor(professor);
        return new ResponseEntity<>(profess, HttpStatus.CREATED);

    }

    @GetMapping("/{id}")
    public ResponseEntity<ProfessorResponseDto> getProfessorById(@PathVariable Long id){
        ProfessorResponseDto profess = professorService.getProfessorById(id);
        return ResponseEntity.ok(profess);
    }

    @GetMapping
    public ResponseEntity<List<ProfessorResponseDto>> getProfessors(){
        List<ProfessorResponseDto> professorList = professorService.getAllProfessors();
        return ResponseEntity.ok(professorList);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProfessor(@PathVariable Long id){
        Boolean deleted = professorService.deleteProfessor(id);
        if(deleted) return ResponseEntity.ok("Professor deleted successfully");
        return new ResponseEntity<>("Did Not find the professor", HttpStatus.NOT_FOUND);
    }


    @GetMapping("/{id}/students")
    public ResponseEntity<ProfessorResponseDto> getProfessorWithStudents(@PathVariable Long id) {
        ProfessorResponseDto profess = professorService.getProfessorByIdWithStudents(id);
        return ResponseEntity.ok(profess);
    }
}

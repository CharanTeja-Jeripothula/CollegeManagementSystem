package com.charanjeri.practice.CollegeManagementSystem.controller;

import com.charanjeri.practice.CollegeManagementSystem.dto.StudentRequestDto;
import com.charanjeri.practice.CollegeManagementSystem.dto.StudentResponseDto;
import com.charanjeri.practice.CollegeManagementSystem.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    @PostMapping("/create")
    public ResponseEntity<StudentResponseDto> createStudent(@RequestBody StudentRequestDto studentRequestDto) {
        StudentResponseDto studentResponseDto = studentService.createStudent(studentRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(studentResponseDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDto> getStudentById(@PathVariable Long id) {
        StudentResponseDto studentResponseDto = studentService.getStudentById(id);
        return ResponseEntity.ok(studentResponseDto);
    }

    @GetMapping
    public ResponseEntity<List<StudentResponseDto>> getAllStudents(){
        List<StudentResponseDto> studentResponseDtos = studentService.getAllStudents();
        return ResponseEntity.ok(studentResponseDtos);
    }

    @PutMapping("/learnSubject")
    public ResponseEntity<String> studentLearnSubject(@RequestParam Long studentId, @RequestParam Long subjectId) {
        Boolean result = studentService.studentLearnSubject(studentId, subjectId);
        if(result) return ResponseEntity.ok("Subject assigned to student successfully");
        return new ResponseEntity<>("Unable to assign subject to student", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        Boolean deleted = studentService.deleteStudent(id);
        if(deleted) return ResponseEntity.ok("Student deleted successfully");
        return new ResponseEntity<>("Did Not find the student", HttpStatus.NOT_FOUND);
    }

}

package com.charanjeri.practice.CollegeManagementSystem.service.impl;

import com.charanjeri.practice.CollegeManagementSystem.dto.StudentRequestDto;
import com.charanjeri.practice.CollegeManagementSystem.dto.StudentResponseDto;
import com.charanjeri.practice.CollegeManagementSystem.entity.AdmissionRecord;
import com.charanjeri.practice.CollegeManagementSystem.entity.Professor;
import com.charanjeri.practice.CollegeManagementSystem.entity.Student;
import com.charanjeri.practice.CollegeManagementSystem.entity.Subject;
import com.charanjeri.practice.CollegeManagementSystem.repository.ProfessorRepository;
import com.charanjeri.practice.CollegeManagementSystem.repository.StudentRepository;
import com.charanjeri.practice.CollegeManagementSystem.repository.SubjectRepository;
import com.charanjeri.practice.CollegeManagementSystem.service.StudentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;
    private final ProfessorRepository professorRepository;

    @Override
    @Transactional
    public StudentResponseDto createStudent(StudentRequestDto studentRequestDto) {
        Student student = Student.builder()
                .name(studentRequestDto.getName())
                .build();
        AdmissionRecord admissionRecord = AdmissionRecord.builder()
                .fees(studentRequestDto.getFees())
                .build();
        student.setAdmissionRecord(admissionRecord);
        Student savedStudent = studentRepository.save(student);
        return StudentResponseDto.builder()
                .id(savedStudent.getId())
                .name(savedStudent.getName())
                .fees(savedStudent.getAdmissionRecord().getFees())
                .build();
    }

    @Override
    public StudentResponseDto getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Student not found with id: " + id));
        return StudentResponseDto.builder()
                .id(student.getId())
                .name(student.getName())
                .fees(student.getAdmissionRecord().getFees())
                .subjects(student.getSubjects().stream()
                                .map(Subject::getTitle)
                                .collect(Collectors.toList()))
                .build();
    }

    @Override
    public List<StudentResponseDto> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        return students.stream()
                .map(student -> StudentResponseDto.builder()
                        .id(student.getId())
                        .name(student.getName())
                        .fees(student.getAdmissionRecord().getFees())
                        .build())
                .toList();
    }

    @Override
    public Boolean studentLearnSubject(Long studentId, Long subjectId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new NoSuchElementException("Student not found with id: " + studentId));
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new NoSuchElementException("Subject not found with id: " + subjectId));
        if(student.getSubjects().contains(subject)) {
            System.out.println("student.getSubjects() = " + student.getSubjects());
            return false; // Student is already learning this subject
        }
        student.getSubjects().add(subject);
        Professor professor = subject.getProfessor();
        professor.getStudents().add(student);
        if(!(student.getProfessors().contains(professor)))
            student.getProfessors().add(professor);
        professorRepository.save(professor);
        studentRepository.save(student);
        return true;


    }

    @Override
    public Boolean deleteStudent(Long id) {
        if(studentRepository.existsById(id)){
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }
}

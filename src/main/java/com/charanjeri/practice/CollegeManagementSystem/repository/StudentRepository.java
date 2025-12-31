package com.charanjeri.practice.CollegeManagementSystem.repository;

import com.charanjeri.practice.CollegeManagementSystem.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
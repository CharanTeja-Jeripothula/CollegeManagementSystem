package com.charanjeri.practice.CollegeManagementSystem.repository;

import com.charanjeri.practice.CollegeManagementSystem.entity.Professor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {

    @Query("SELECT p FROM Professor p LEFT JOIN FETCH p.subjects WHERE p.id = :id")
    Optional<Professor> findByIdWithSubjects(@Param("id") Long id);

    @Query("SELECT p FROM Professor p LEFT JOIN FETCH p.students WHERE p.id = :id")
    Professor findByIdWithStudents(@Param("id") Long id);
}
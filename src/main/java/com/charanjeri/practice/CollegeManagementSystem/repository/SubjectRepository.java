package com.charanjeri.practice.CollegeManagementSystem.repository;

import com.charanjeri.practice.CollegeManagementSystem.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import java.util.Optional;

public interface SubjectRepository extends JpaRepository<Subject, Long> {
    @Query(" SELECT su FROM Subject su LEFT JOIN FETCH su.students WHERE su.id = :id ")
    Optional<Subject> findByIdWithSubject(Long id);
}
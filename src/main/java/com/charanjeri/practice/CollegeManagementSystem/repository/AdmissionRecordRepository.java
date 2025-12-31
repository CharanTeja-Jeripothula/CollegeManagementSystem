package com.charanjeri.practice.CollegeManagementSystem.repository;

import com.charanjeri.practice.CollegeManagementSystem.entity.AdmissionRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdmissionRecordRepository extends JpaRepository<AdmissionRecord, Long> {
}
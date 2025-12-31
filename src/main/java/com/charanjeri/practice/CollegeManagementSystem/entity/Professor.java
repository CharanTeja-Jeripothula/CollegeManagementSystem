package com.charanjeri.practice.CollegeManagementSystem.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Professor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @ManyToMany(mappedBy = "professors")
    private List<Student> students = new ArrayList<>();

    @OneToMany(mappedBy = "professor", cascade = {CascadeType.ALL}, orphanRemoval = true)
    private List<Subject> subjects = new ArrayList<>();


}

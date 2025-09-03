package com.interview.assignment.school_management.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Teacher {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String subject;
    private int experienceYears;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
}


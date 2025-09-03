package com.interview.assignment.school_management.dto;

import lombok.Data;

@Data
public class TeacherDTO {
    private String name;
    private String subject;
    private int experienceYears;
    private Long userId;
}

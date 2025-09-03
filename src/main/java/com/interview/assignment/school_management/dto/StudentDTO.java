package com.interview.assignment.school_management.dto;

import lombok.Data;

@Data
public class StudentDTO {
    private String name;
    private int age;
    private String grade;
    private Long userId;
}
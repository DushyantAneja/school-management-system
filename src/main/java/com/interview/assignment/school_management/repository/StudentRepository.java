package com.interview.assignment.school_management.repository;

import com.interview.assignment.school_management.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}

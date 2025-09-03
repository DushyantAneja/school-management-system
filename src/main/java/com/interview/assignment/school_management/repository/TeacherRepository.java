package com.interview.assignment.school_management.repository;

import com.interview.assignment.school_management.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {
}

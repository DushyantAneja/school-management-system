package com.interview.assignment.school_management.service;

import com.interview.assignment.school_management.repository.StudentRepository;
import com.interview.assignment.school_management.repository.TeacherRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
public class SchedulerService {

    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;

    public SchedulerService(StudentRepository studentRepository, TeacherRepository teacherRepository) {
        this.studentRepository = studentRepository;
        this.teacherRepository = teacherRepository;
    }

    // Daily report at midnight
//    @Scheduled(cron = "0 0 0 * * ?")
    @Scheduled(initialDelay = 10000, fixedDelay = 100000)  // for every 10 sec report generation for testing purpose
    public void generateDailyReport() {

        long studentCount = studentRepository.count();
        long teacherCount = teacherRepository.count();
        Map<String, Object> report = new HashMap<>();
        report.put("timestamp", LocalDateTime.now().toString());
        report.put("studentCount", studentCount);
        report.put("teacherCount", teacherCount);

        String reportMessage = String.format("Daily Report: %s - Students: %d, Teachers: %d",
                report.get("timestamp"),
                studentCount,
                teacherCount);

        System.out.println("Generated daily report: " + reportMessage);
    }
}
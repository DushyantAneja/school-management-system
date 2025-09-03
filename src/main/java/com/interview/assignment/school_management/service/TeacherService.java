package com.interview.assignment.school_management.service;

import com.interview.assignment.school_management.dto.TeacherDTO;
import com.interview.assignment.school_management.entity.Role;
import com.interview.assignment.school_management.entity.Teacher;
import com.interview.assignment.school_management.entity.User;
import com.interview.assignment.school_management.repository.TeacherRepository;
import com.interview.assignment.school_management.repository.UserRepository;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
 import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
//import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TeacherService {
    private final TeacherRepository teacherRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
//    private final KafkaTemplate<String, String> kafkaTemplate;

    public TeacherService(TeacherRepository teacherRepository, UserRepository userRepository, ModelMapper modelMapper) {
        this.teacherRepository = teacherRepository;
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
//        this.kafkaTemplate = kafkaTemplate;
    }

    @Cacheable(value = "teachers")
    public List<TeacherDTO> getAllTeachers() {
        return teacherRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Cacheable(value = "teachers", key = "#id")
    public TeacherDTO getTeacherById(Long id) {
        Teacher teacher = teacherRepository.findById(id).orElseThrow(() -> new RuntimeException("Teacher not found"));
        return convertToDTO(teacher);
    }

    public TeacherDTO createTeacher(TeacherDTO dto) {
        User user = userRepository.findById(dto.getUserId()).orElseThrow(() -> new RuntimeException("User not found"));
        if (user.getRole() != Role.TEACHER) {
            throw new RuntimeException("User must be TEACHER role");
        }
        Teacher teacher = Teacher.builder()
                .name(dto.getName())
                .subject(dto.getSubject())
                .experienceYears(dto.getExperienceYears())
                .user(user)
                .build();
        Teacher saved = teacherRepository.save(teacher);
//        kafkaTemplate.send("teacher-events", "Teacher created: " + saved.getId());
        return convertToDTO(saved);
    }

    @CachePut(value = "teachers", key = "#id")
    public TeacherDTO updateTeacher(Long id, TeacherDTO dto) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        teacher.setName(dto.getName());
        teacher.setSubject(dto.getSubject());
        teacher.setExperienceYears(dto.getExperienceYears());

        if (dto.getUserId() != null) {
            User user = userRepository.findById(dto.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found"));
            if (user.getRole() != Role.TEACHER) {
                throw new RuntimeException("User must be TEACHER role");
            }
            teacher.setUser(user);
        }

        Teacher updated = teacherRepository.save(teacher);
        return convertToDTO(updated);
    }

    @CacheEvict(value = "teachers", key = "#id")
    public void deleteTeacher(Long id) {
        teacherRepository.deleteById(id);
    }

    private TeacherDTO convertToDTO(Teacher teacher) {
        TeacherDTO dto = modelMapper.map(teacher, TeacherDTO.class);
        dto.setUserId(teacher.getUser().getId());
        return dto;
    }
}

package com.interview.assignment.school_management.service;

import com.interview.assignment.school_management.dto.StudentDTO;
import com.interview.assignment.school_management.entity.Role;
import com.interview.assignment.school_management.entity.Student;
import com.interview.assignment.school_management.entity.User;
import com.interview.assignment.school_management.repository.StudentRepository;
import com.interview.assignment.school_management.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
//import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
//    private final KafkaTemplate<String, String> kafkaTemplate;

    public StudentService(StudentRepository studentRepository, UserRepository userRepository, ModelMapper modelMapper) {
        this.studentRepository = studentRepository;
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
//        this.kafkaTemplate = kafkaTemplate;
    }

    @Cacheable(value = "students")
    public List<StudentDTO> getAllStudents() {
        return studentRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Cacheable(value = "students", key = "#id")
    public StudentDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id " + id));
        return convertToDTO(student);
    }

    public StudentDTO createStudent(StudentDTO dto) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found with id " + dto.getUserId()));

        if (user.getRole() != Role.STUDENT) {
            throw new IllegalArgumentException("User must have STUDENT role");
        }

        Student student = Student.builder()
                .name(dto.getName())
                .grade(dto.getGrade())
                .age(dto.getAge())
                .user(user)
                .build();

        Student saved = studentRepository.save(student);

        // Produce Kafka event
//        kafkaTemplate.send("student-events", "Student created: " + saved.getId());
        return convertToDTO(saved);
    }

    @CachePut(value = "students", key = "#id")
    public StudentDTO updateStudent(Long id, StudentDTO dto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id " + id));

        student.setName(dto.getName());
        student.setGrade(dto.getGrade());
        student.setAge(dto.getAge());

        if (dto.getUserId() != null) {
            User user = userRepository.findById(dto.getUserId())
                    .orElseThrow(() -> new IllegalArgumentException("User not found with id " + dto.getUserId()));

            if (user.getRole() != Role.STUDENT) {
                throw new IllegalArgumentException("User must have STUDENT role");
            }
            student.setUser(user);
        }

        Student updated = studentRepository.save(student);
        return convertToDTO(updated);
    }

    @CacheEvict(value = "students", key = "#id")
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new IllegalArgumentException("Student not found with id " + id);
        }
        studentRepository.deleteById(id);
    }

    private StudentDTO convertToDTO(Student student) {
        StudentDTO dto = modelMapper.map(student, StudentDTO.class);
        dto.setUserId(student.getUser().getId());
        return dto;
    }
}
// need to see the chachePut for update api and orElseThrow me kya error bhijwama hai
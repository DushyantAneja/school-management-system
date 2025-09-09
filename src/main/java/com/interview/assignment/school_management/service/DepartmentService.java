package com.interview.assignment.school_management.service;

import com.interview.assignment.school_management.entity.Department;
import com.interview.assignment.school_management.repository.DepartmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class DepartmentService {

    private DepartmentRepository repository;

    DepartmentService(DepartmentRepository repository){
        this.repository=repository;
    }

    public List<Department> getDepartments(){
        return this.repository.findAll();
    }

    public Department createDepartment(Department department){
        repository.findByCode(department.getCode())
                .orElseThrow(()-> new RuntimeException("Resource already existed"));

        return this.repository.save(department);
    }
}

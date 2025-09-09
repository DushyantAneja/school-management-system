package com.interview.assignment.school_management.controller;

import com.interview.assignment.school_management.entity.Department;
import com.interview.assignment.school_management.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/department")
public class DepartmentController {

    private DepartmentService service;

    public DepartmentController(DepartmentService service) {
        this.service = service;
    }

    @GetMapping()
    public ResponseEntity<List<Department>> getDepartments(){
        List< Department> departmentList =this.service.getDepartments();
        return new ResponseEntity<>(departmentList, HttpStatus.OK);
    }

    @PostMapping()
    public Department getDepartments(@RequestBody Department department){
        return this.service.createDepartment(department);
    }
}

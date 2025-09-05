package com.interview.assignment.school_management.controller;

import com.interview.assignment.school_management.entity.Department;
import com.interview.assignment.school_management.service.DepartmentService;

import java.util.List;

@RestController
@RequestMapping("/api/department")
public class DepartmentController {
    private DepartmentService service;

    @GetMapping()
    public ResponseEntity<List<Department>> getDepartments(){
        List< Department> departmentList =this.service.getDepartments();
        return new ResponseEntity<>(departmentList, HttpStatus.OK)
    }

    @PostMapping()
    public Department getDepartments(Department department){
        Department depart =this.service.createDepartment(department);
        return depart;
    }
}

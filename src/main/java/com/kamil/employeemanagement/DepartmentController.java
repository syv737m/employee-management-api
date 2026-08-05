package com.kamil.employeemanagement;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping("/department")
    public List<Department> getDepartments() {
        return departmentService.getDepartments();
    }

    @PostMapping("/department")
    public void addDepartment(@RequestBody Department department) {
        departmentService.addDepartment(department);
    }
}
package com.studentmgt.studentmgt.controllers;

import com.studentmgt.studentmgt.models.Department;
import com.studentmgt.studentmgt.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/department")
@RequiredArgsConstructor
public class DepartmentController {
    private final DepartmentService departmentService;

    @PostMapping
    public Department createDepartment(@RequestBody Department department){
            return departmentService.createDepartment(department);
    }

    @GetMapping
    public List<Department> getAllDepartments(){
        return departmentService.getAllDepartments();
    }

    @GetMapping("/{id}")
    public Department getDepartmentById(@PathVariable Long Id){
        return departmentService.getDepartmentId(Id);
    }

    @PostMapping("/{id}")
    public Department updateDepartment(@PathVariable Long Id,@RequestBody Department department){
        return departmentService.updateDepartment(Id,department);
    }
    public void deleteById(@PathVariable Long Id){
        departmentService.deleteDepartment(Id);
    }
}


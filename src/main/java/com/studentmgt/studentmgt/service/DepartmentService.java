package com.studentmgt.studentmgt.service;

import com.studentmgt.studentmgt.models.Department;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface DepartmentService {
    Department createDepartment(Department department);
    List<Department> getAllDepartments();
    Department getDepartmentId(Long Id);
    void deleteDepartment(Long Id);
    Department updateDepartment(Long id, Department department);
}

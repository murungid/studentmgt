package com.studentmgt.studentmgt.service;

import com.studentmgt.studentmgt.models.Department;
import com.studentmgt.studentmgt.repo.DepartmentRepo;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepo departmentRepo;


    @Override
    public Department createDepartment(Department department) {
        return departmentRepo.save(department);
    }

    @Override
    public List<Department> getAllDepartments() {
        return departmentRepo.findAll();
    }

    @Override
    public Department getDepartmentId(Long id) {
        return departmentRepo.findById(id).
                orElseThrow(()->new RuntimeException("Department not found with id:  " + id));
    }

    @Override
    public void deleteDepartment(Long Id) {
        departmentRepo.deleteById(Id);

    }
}

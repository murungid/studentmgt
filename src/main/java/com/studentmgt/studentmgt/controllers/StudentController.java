package com.studentmgt.studentmgt.controllers;

import com.studentmgt.studentmgt.models.Student;
import com.studentmgt.studentmgt.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @PostMapping
    public Student createStudent(@RequestBody Student student){

        return studentService.createStudent(student);
    }

    @GetMapping
    public List<Student>  getAllStudents(){

        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student  getStudentById(@PathVariable Long Id){

        return studentService.getStudentById(Id);
    }

    @PostMapping("/{id}")
    public Student updateStudent(@PathVariable Long Id,@RequestBody Student student){
        return studentService.updateStudent(Id,student);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long Id){

        studentService.deleteStudent(Id);
    }
}

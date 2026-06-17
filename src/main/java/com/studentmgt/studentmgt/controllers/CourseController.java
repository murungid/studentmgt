package com.studentmgt.studentmgt.controllers;

import com.studentmgt.studentmgt.models.Course;
import com.studentmgt.studentmgt.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/courses")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;

    @PostMapping
    public Course createCourse(@RequestBody Course course){
        return courseService.createCourse(course);
    }

    @GetMapping
    public List<Course> getAllCourses(){
        return courseService.getAllCourses();
    }

    @GetMapping("/{id}")
    public Course getCourseById(@PathVariable Long Id){
        return courseService.getCourseId(Id);
    }

    public void deleteCourseById(@PathVariable Long id){
        courseService.de
    }


}

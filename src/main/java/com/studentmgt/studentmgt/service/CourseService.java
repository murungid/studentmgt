package com.studentmgt.studentmgt.service;

import com.studentmgt.studentmgt.models.Course;
import com.studentmgt.studentmgt.models.Department;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CourseService {
    Course createCourse(Course course);
    List<Course> getAllCourses();
    Course getCourseId(Long Id);
    void deleteCourse(Long Id);
}

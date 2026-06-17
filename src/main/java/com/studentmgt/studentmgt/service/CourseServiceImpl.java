package com.studentmgt.studentmgt.service;

import com.studentmgt.studentmgt.models.Course;
import com.studentmgt.studentmgt.repo.CourseRepo;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService{
    private CourseRepo courseRepo;

    @Override
    public Course createCourse(Course course) {
        return courseRepo.save(course);
    }

    @Override
    public List<Course> getAllCourses() {
        return courseRepo.findAll();
    }

    @Override
    public Course getCourseId(Long Id) {
        return courseRepo.findById(Id)
                .orElseThrow(()-> new RuntimeException("Course not found with id" + Id));
    }

    @Override
    public void deleteCourse(Long Id) {
            courseRepo.deleteById(Id);
    }
}

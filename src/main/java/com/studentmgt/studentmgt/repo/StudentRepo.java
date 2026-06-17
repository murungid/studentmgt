package com.studentmgt.studentmgt.repo;

import com.studentmgt.studentmgt.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student,Long> {
}

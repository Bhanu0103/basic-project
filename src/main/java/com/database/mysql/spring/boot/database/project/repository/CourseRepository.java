package com.database.mysql.spring.boot.database.project.repository;

import com.database.mysql.spring.boot.database.project.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository  extends JpaRepository<Course,Integer> {
}

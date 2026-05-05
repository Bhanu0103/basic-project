package com.database.mysql.spring.boot.database.project.service;

import com.database.mysql.spring.boot.database.project.model.Course;

import java.util.List;
import java.util.Optional;

public interface CourseService {

    public String courseUpSet(Course course);

    public Optional<Course> getCourseById(Integer cid);

    public List<Course> getAllCourses();

    public String deleteById(Integer cid);
}

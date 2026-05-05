package com.database.mysql.spring.boot.database.project.service.impl;

import com.database.mysql.spring.boot.database.project.model.Course;
import com.database.mysql.spring.boot.database.project.repository.CourseRepository;
import com.database.mysql.spring.boot.database.project.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Override
    public String courseUpSet(Course course) {
        courseRepository.save(course);
        return "course got success";
    }

    @Override
    public Optional<Course> getCourseById(Integer cid) {
        Optional<Course> getCourse = courseRepository.findById(cid);
        if(getCourse.isPresent()){
            return Optional.of(getCourse.get());
        }
        return  null;
    }

    @Override
    public List<Course> getAllCourses() {
        List<Course> allCourses = courseRepository.findAll();
        return  allCourses;
    }

    @Override
    public String deleteById(Integer cid) {
        if(courseRepository.existsById(cid)){
            courseRepository.deleteById(cid);
        }
        return "Record not deleted....!";
    }
}

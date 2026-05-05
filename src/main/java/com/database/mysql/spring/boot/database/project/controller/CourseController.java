package com.database.mysql.spring.boot.database.project.controller;

import com.database.mysql.spring.boot.database.project.model.Course;
import com.database.mysql.spring.boot.database.project.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/start")
public class CourseController {
    @Autowired
    private CourseService courseService;
    @PostMapping("/course/create")
    public ResponseEntity<String> createCourse(@RequestBody Course course){
        System.out.println("Received in the controller: name=" + course.getName() + ", price=" + course.getPrice());
        String status = courseService.courseUpSet(course);
        return new ResponseEntity<>(status, HttpStatus.OK);
    }


    @DeleteMapping("/course/{courseid}")
    public ResponseEntity<String> deleteCourse(@PathVariable Integer cid){
       String status =  courseService.deleteById(cid);
       return new ResponseEntity<>(status, HttpStatus.OK);
    }

    @PutMapping("/course/updates")
    public ResponseEntity<String> updateCourse(@RequestBody Course course){
        String status = courseService.courseUpSet(course);
        return new ResponseEntity<>(status, HttpStatus.CREATED);
    }

    @GetMapping("/course/{coursesId}")
    public ResponseEntity<Optional<Course>> getCourse(@PathVariable Integer cid) {
       Optional<Course>  getCourse =courseService.getCourseById(cid);
       return new ResponseEntity<>(getCourse, HttpStatus.OK);
    }

    @GetMapping("/courses")
    public ResponseEntity<List<Course>> getAllCourses(){
       List<Course> courses = courseService.getAllCourses();
        return new ResponseEntity<>(courses, HttpStatus.OK);
    }
}

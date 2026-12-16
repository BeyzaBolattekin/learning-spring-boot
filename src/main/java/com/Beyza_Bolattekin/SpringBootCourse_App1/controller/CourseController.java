package com.Beyza_Bolattekin.SpringBootCourse_App1.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.CourseRequest;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.CourseResponse;
import com.Beyza_Bolattekin.SpringBootCourse_App1.entity.Course;
import com.Beyza_Bolattekin.SpringBootCourse_App1.service.CourseService;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/courses")
    public List<CourseResponse> findAll() {
        return courseService.findAll();
    }

    @GetMapping("/courses/{id}")
    public CourseResponse findById(@PathVariable int id) {
        return courseService.findById(id);
    }

    @PostMapping("/")
    public ResponseEntity<Course> save(
            @RequestBody CourseRequest request) {
        Course saved = courseService.save(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Course> update(
            @PathVariable int id,
            @RequestBody CourseRequest request) {

        return ResponseEntity.ok(courseService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable int id) {
        courseService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/instructor/{instructorId}")
    public ResponseEntity<List<Course>> findByInstructorId(@PathVariable int instructorId) {
        return ResponseEntity.ok(courseService.findByInstructorId(instructorId));
    }

}

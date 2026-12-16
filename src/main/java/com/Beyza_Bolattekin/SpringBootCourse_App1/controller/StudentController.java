package com.Beyza_Bolattekin.SpringBootCourse_App1.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.StudentDetailResponse;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.StudentRequest;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.StudentResponse;
import com.Beyza_Bolattekin.SpringBootCourse_App1.service.EnrollmentService;
import com.Beyza_Bolattekin.SpringBootCourse_App1.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class StudentController {

    private final StudentService studentService;
    private final EnrollmentService enrollmentService;

    public StudentController(StudentService studentService,
            EnrollmentService enrollmentService) {
        this.studentService = studentService;
        this.enrollmentService = enrollmentService;
    }

    @GetMapping("/students")
    public List<StudentResponse> getAll() {
        return studentService.findAll();
    }

    @GetMapping("/students/{id}")
    public StudentDetailResponse getById(@PathVariable int id) {
        return studentService.findById(id);
    }

    @PostMapping("/students")
    @ResponseStatus(HttpStatus.CREATED)
    public StudentResponse create(@Valid @RequestBody StudentRequest request) {
        return studentService.create(request);
    }

    @PutMapping("/students/{id}")
    public StudentResponse update(@PathVariable int id,
            @Valid @RequestBody StudentRequest request) {
        return studentService.update(id, request);
    }

    @DeleteMapping("/students/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {
        studentService.deleteById(id);
    }

    @GetMapping("/courses/{courseId}/students")
    public List<StudentResponse> getByCourse(@PathVariable int courseId) {
        return studentService.findByCourseId(courseId);
    }

    @PutMapping("/courses/{courseId}/students/{studentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void enroll(@PathVariable int courseId, @PathVariable int studentId) {
        enrollmentService.enroll(courseId, studentId);
    }

    @DeleteMapping("/courses/{courseId}/students/{studentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void unenroll(@PathVariable int courseId, @PathVariable int studentId) {
        enrollmentService.unenroll(courseId, studentId);
    }
}

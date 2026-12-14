package com.Beyza_Bolattekin.SpringBootCourse_App1.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.InstructorRequest;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.InstructorResponse;
import com.Beyza_Bolattekin.SpringBootCourse_App1.entity.Instructor;
import com.Beyza_Bolattekin.SpringBootCourse_App1.service.InstructorService;

@RestController
@RequestMapping("/instructors")
public class InstructorController {

    private InstructorService instructorService;

    public InstructorController(InstructorService theInstructorService) {
        instructorService = theInstructorService;
    }

    @GetMapping("/")
    public List<Instructor> findAll() {
        return instructorService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Instructor> findById(@PathVariable int id) {
        Instructor instructor = instructorService.findById(id);
        return ResponseEntity.ok(instructor);
    }

    @PostMapping("/")
    public ResponseEntity<Instructor> save(
            @RequestBody InstructorRequest request) {

        Instructor saved = instructorService.save(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Instructor> update(
            @PathVariable int id,
            @RequestBody InstructorRequest request) {

        Instructor updated = instructorService.update(id, request);

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        instructorService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/details")
    public InstructorResponse getInstructorWithDetailAndCourses(@PathVariable int id) {
        return instructorService.getWithCourses(id);
    }

}

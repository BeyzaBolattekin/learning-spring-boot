package com.Beyza_Bolattekin.SpringBootCourse_App1.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Beyza_Bolattekin.SpringBootCourse_App1.entity.InstructorDetail;
import com.Beyza_Bolattekin.SpringBootCourse_App1.service.InstructorDetailService;

@RestController
@RequestMapping("/instructor-detail")
public class InstructorDetailController {

    private InstructorDetailService instructorDetailService;

    public InstructorDetailController(InstructorDetailService theInstructorDetailService) {
        instructorDetailService = theInstructorDetailService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<InstructorDetail> findById(@PathVariable int id) {
        InstructorDetail instructorDetail = instructorDetailService.findById(id);
        return ResponseEntity.ok(instructorDetail);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable int id) {
        instructorDetailService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}

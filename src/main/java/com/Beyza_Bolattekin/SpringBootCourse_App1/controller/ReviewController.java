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

import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.ReviewRequest;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.ReviewResponse;
import com.Beyza_Bolattekin.SpringBootCourse_App1.service.ReviewService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @GetMapping("/courses/{courseId}/reviews")
    public List<ReviewResponse> getByCourse(@PathVariable int courseId) {
        return reviewService.findByCourseId(courseId);
    }

    @PostMapping("/courses/{courseId}/reviews")
    @ResponseStatus(HttpStatus.CREATED)
    public ReviewResponse create(@PathVariable int courseId,
            @Valid @RequestBody ReviewRequest request) {
        return reviewService.create(courseId, request);
    }

    @GetMapping("/reviews/{id}")
    public ReviewResponse getById(@PathVariable int id) {
        return reviewService.findById(id);
    }

    @PutMapping("/reviews/{id}")
    public ReviewResponse update(@PathVariable int id,
            @Valid @RequestBody ReviewRequest request) {
        return reviewService.update(id, request);
    }

    @DeleteMapping("/reviews/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {
        reviewService.deleteById(id);
    }
}

package com.Beyza_Bolattekin.SpringBootCourse_App1.service;

import java.util.List;

import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.ReviewRequest;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.ReviewResponse;

public interface ReviewService {

    List<ReviewResponse> findByCourseId(int courseId);

    ReviewResponse findById(int id);

    ReviewResponse create(int courseId, ReviewRequest request);

    ReviewResponse update(int id, ReviewRequest request);

    void deleteById(int id);
}

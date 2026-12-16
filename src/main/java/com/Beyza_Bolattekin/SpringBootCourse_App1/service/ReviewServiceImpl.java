package com.Beyza_Bolattekin.SpringBootCourse_App1.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.Beyza_Bolattekin.SpringBootCourse_App1.dao.CourseRepository;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dao.ReviewRepository;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.ReviewRequest;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.ReviewResponse;
import com.Beyza_Bolattekin.SpringBootCourse_App1.entity.Course;
import com.Beyza_Bolattekin.SpringBootCourse_App1.entity.Review;

import jakarta.transaction.Transactional;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final CourseRepository courseRepository;

    public ReviewServiceImpl(ReviewRepository reviewRepository,
            CourseRepository courseRepository) {
        this.reviewRepository = reviewRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    @Transactional
    public List<ReviewResponse> findByCourseId(int courseId) {
        if (!courseRepository.existsById(courseId)) {
            throw notFound("Kurs bulunamadı: " + courseId);
        }
        return reviewRepository.findByCourseId(courseId).stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public ReviewResponse findById(int id) {
        return toResponse(getOrThrow(id));
    }

    @Override
    @Transactional
    public ReviewResponse create(int courseId, ReviewRequest request) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> notFound("Kurs bulunamadı: " + courseId));

        Review review = new Review();
        review.setComment(request.comment());
        course.addReview(review);

        courseRepository.flush();
        return toResponse(review);
    }

    @Override
    @Transactional
    public ReviewResponse update(int id, ReviewRequest request) {
        Review review = getOrThrow(id);
        review.setComment(request.comment());
        return toResponse(review);
    }

    @Override
    @Transactional
    public void deleteById(int id) {
        if (!reviewRepository.existsById(id)) {
            throw notFound("Yorum bulunamadı: " + id);
        }
        reviewRepository.deleteById(id);
    }

    private Review getOrThrow(int id) {
        return reviewRepository.findById(id)
                .orElseThrow(() -> notFound("Yorum bulunamadı: " + id));
    }

    private ReviewResponse toResponse(Review r) {
        return new ReviewResponse(r.getId(), r.getComment());
    }

    private ResponseStatusException notFound(String message) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, message);
    }
}
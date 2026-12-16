package com.Beyza_Bolattekin.SpringBootCourse_App1.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.Beyza_Bolattekin.SpringBootCourse_App1.dao.CourseRepository;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dao.InstructorRepository;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.CourseRequest;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.CourseResponse;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.InstructorSummary;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.ReviewResponse;
import com.Beyza_Bolattekin.SpringBootCourse_App1.entity.Course;
import com.Beyza_Bolattekin.SpringBootCourse_App1.entity.Instructor;

import jakarta.transaction.Transactional;

@Service
public class CourseServiceImpl implements CourseService {

    CourseRepository courseRepository;
    InstructorRepository instructorRepository;

    public CourseServiceImpl(
            CourseRepository courseRepository,
            InstructorRepository instructorRepository) {

        this.courseRepository = courseRepository;
        this.instructorRepository = instructorRepository;
    }

    @Override
    public void deleteById(int id) {
        courseRepository.deleteById(id);
    }

    @Override
    @Transactional
    public Course save(CourseRequest request) {

        Course course = new Course(request.getTitle());

        if (request.getInstructorId() != null) {

            Instructor instructor = instructorRepository
                    .findById(request.getInstructorId())
                    .orElseThrow(() -> new RuntimeException("Instructor not found"));

            instructor.add(course);
        }

        return courseRepository.save(course);
    }

    @Override
    @Transactional
    public Course update(int id, CourseRequest request) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        if (request.getTitle() != null) {
            course.setTitle(request.getTitle());
        }

        if (request.getInstructorId() != null) {

            Instructor instructor = instructorRepository
                    .findById(request.getInstructorId())
                    .orElseThrow(() -> new RuntimeException("Instructor not found"));

            instructor.add(course);
        }

        return course;
    }

    @Override
    public List<Course> findByInstructorId(int instructorId) {
        return courseRepository.findByInstructor_Id(instructorId);
    }

    @Transactional
    public List<CourseResponse> findAll() {
        return courseRepository.findAllWithInstructorAndReviews().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public CourseResponse findById(int id) {
        return courseRepository.findByIdWithDetails(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Kurs bulunamadı: " + id));
    }

    private CourseResponse toResponse(Course c) {
        Instructor i = c.getInstructor();

        InstructorSummary instructor = i == null ? null
                : new InstructorSummary(i.getId(), i.getFirstName(), i.getLastName());

        List<ReviewResponse> reviews = c.getReviews().stream()
                .map(r -> new ReviewResponse(r.getId(), r.getComment()))
                .toList();

        return new CourseResponse(c.getId(), c.getTitle(), instructor, reviews);
    }

}

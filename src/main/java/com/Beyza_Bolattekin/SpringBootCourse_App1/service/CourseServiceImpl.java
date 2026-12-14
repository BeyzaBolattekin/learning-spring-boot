package com.Beyza_Bolattekin.SpringBootCourse_App1.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.Beyza_Bolattekin.SpringBootCourse_App1.dao.CourseRepository;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dao.InstructorRepository;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.CourseRequest;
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
    public Course findById(int id) {
        Optional<Course> dbCourse = courseRepository.findById(id);
        Course tempCourse = null;
        if (dbCourse.isPresent()) {
            tempCourse = dbCourse.get();
        } else {
            throw new RuntimeException("no Course found due to given id" + id);
        }

        return tempCourse;

    }

    @Override
    public List<Course> findAll() {
        return courseRepository.findAll();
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

}

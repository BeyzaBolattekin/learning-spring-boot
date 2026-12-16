package com.Beyza_Bolattekin.SpringBootCourse_App1.service;

import java.util.List;

import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.CourseRequest;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.CourseResponse;
import com.Beyza_Bolattekin.SpringBootCourse_App1.entity.Course;

public interface CourseService {

    CourseResponse findById(int id);

    List<CourseResponse> findAll();

    void deleteById(int id);

    Course save(CourseRequest request);

    Course update(int id, CourseRequest request);

    List<Course> findByInstructorId(int instructorId);

}

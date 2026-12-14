package com.Beyza_Bolattekin.SpringBootCourse_App1.service;

import java.util.List;

import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.InstructorRequest;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.InstructorResponse;
import com.Beyza_Bolattekin.SpringBootCourse_App1.entity.Instructor;

public interface InstructorService {

    List<Instructor> findAll();

    Instructor findById(int id);

    Instructor save(InstructorRequest request);

    void deleteById(int id);

    Instructor update(int id, InstructorRequest request);

    InstructorResponse getWithCourses(int id);

}

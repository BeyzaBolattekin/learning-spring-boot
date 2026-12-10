package com.Beyza_Bolattekin.SpringBootCourse_App1.service;

import java.util.List;

import com.Beyza_Bolattekin.SpringBootCourse_App1.entity.Instructor;

public interface InstructorService {

    List<Instructor> findAll();

    Instructor findById(int id);

    Instructor save(Instructor instructor);

    void deleteById(int id);

}

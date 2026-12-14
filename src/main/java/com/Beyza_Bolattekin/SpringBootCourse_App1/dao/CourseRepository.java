package com.Beyza_Bolattekin.SpringBootCourse_App1.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Beyza_Bolattekin.SpringBootCourse_App1.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Integer> {

    List<Course> findByInstructor_Id(int instructorId);

}

package com.Beyza_Bolattekin.SpringBootCourse_App1.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.Beyza_Bolattekin.SpringBootCourse_App1.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Integer> {

    List<Course> findByInstructor_Id(int instructorId);

    @Query("""
            select distinct c from Course c
            left join fetch c.instructor
            left join fetch c.reviews
            """)
    List<Course> findAllWithInstructorAndReviews();

    @Query("""
            select c from Course c
            left join fetch c.instructor
            left join fetch c.reviews
            where c.id = :id
            """)
    Optional<Course> findByIdWithDetails(@Param("id") int id);
}

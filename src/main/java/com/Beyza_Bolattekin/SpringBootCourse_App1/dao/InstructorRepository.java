package com.Beyza_Bolattekin.SpringBootCourse_App1.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.Beyza_Bolattekin.SpringBootCourse_App1.entity.Instructor;

public interface InstructorRepository extends JpaRepository<Instructor, Integer> {

    @Query("""
            select i from Instructor i
            left join fetch i.instructorDetail
            where i.id = :id
            """)
    Optional<Instructor> findWithDetail(@Param("id") int id);

    @Query("""
            select i from Instructor i
            left join fetch i.instructorDetail
            left join fetch i.courses
            where i.id = :id
            """)
    Optional<Instructor> findWithDetailAndCourses(@Param("id") int id);

}

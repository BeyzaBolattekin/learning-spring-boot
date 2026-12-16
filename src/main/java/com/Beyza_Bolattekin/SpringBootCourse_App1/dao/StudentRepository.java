package com.Beyza_Bolattekin.SpringBootCourse_App1.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.Beyza_Bolattekin.SpringBootCourse_App1.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    @Query("""
            select s from Student s
            left join fetch s.courses
            where s.id = :id
            """)
    Optional<Student> findByIdWithCourses(@Param("id") int id);

    @Query("select s from Student s join s.courses c where c.id = :courseId")
    List<Student> findByCourseId(@Param("courseId") int courseId);
}

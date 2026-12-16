package com.Beyza_Bolattekin.SpringBootCourse_App1.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.Beyza_Bolattekin.SpringBootCourse_App1.entity.Review;

public interface ReviewRepository extends JpaRepository<Review, Integer> {

    @Query("select r from Course c join c.reviews r where c.id = :courseId")
    List<Review> findByCourseId(@Param("courseId") int courseId);

    @Query("select count(r) > 0 from Course c join c.reviews r where r.id = :reviewId")
    boolean isAttachedToCourse(@Param("reviewId") int reviewId);
}

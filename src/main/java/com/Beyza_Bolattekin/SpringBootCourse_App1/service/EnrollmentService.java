package com.Beyza_Bolattekin.SpringBootCourse_App1.service;

public interface EnrollmentService {
    void enroll(int courseId, int studentId);

    void unenroll(int courseId, int studentId);
}

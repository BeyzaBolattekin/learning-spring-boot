package com.Beyza_Bolattekin.SpringBootCourse_App1.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.Beyza_Bolattekin.SpringBootCourse_App1.dao.CourseRepository;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dao.StudentRepository;
import com.Beyza_Bolattekin.SpringBootCourse_App1.entity.Course;
import com.Beyza_Bolattekin.SpringBootCourse_App1.entity.Student;

import jakarta.transaction.Transactional;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;

    public EnrollmentServiceImpl(CourseRepository courseRepository,
            StudentRepository studentRepository) {
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
    }

    @Override
    @Transactional
    public void enroll(int courseId, int studentId) {
        Course course = getCourse(courseId);
        Student student = getStudent(studentId);
        course.addStudent(student); // Set olduğu için tekrar eklemek zararsız
    }

    @Override
    @Transactional
    public void unenroll(int courseId, int studentId) {
        Course course = getCourse(courseId);
        Student student = getStudent(studentId);
        course.removeStudent(student);
    }

    private Course getCourse(int id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Kurs bulunamadı: " + id));
    }

    private Student getStudent(int id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Öğrenci bulunamadı: " + id));
    }
}

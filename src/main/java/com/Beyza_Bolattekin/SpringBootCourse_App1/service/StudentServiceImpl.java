package com.Beyza_Bolattekin.SpringBootCourse_App1.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.Beyza_Bolattekin.SpringBootCourse_App1.dao.CourseRepository;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dao.StudentRepository;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.CourseSummary;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.StudentDetailResponse;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.StudentRequest;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.StudentResponse;
import com.Beyza_Bolattekin.SpringBootCourse_App1.entity.Student;

import jakarta.transaction.Transactional;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentServiceImpl(StudentRepository studentRepository,
            CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    @Transactional
    public List<StudentResponse> findAll() {
        return studentRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    @Transactional
    public StudentDetailResponse findById(int id) {
        Student s = studentRepository.findByIdWithCourses(id)
                .orElseThrow(() -> notFound("Öğrenci bulunamadı: " + id));

        List<CourseSummary> courses = s.getCourses().stream()
                .map(c -> new CourseSummary(c.getId(), c.getTitle()))
                .toList();

        return new StudentDetailResponse(
                s.getId(), s.getFirstName(), s.getLastName(), s.getEmail(), courses);
    }

    @Override
    @Transactional
    public List<StudentResponse> findByCourseId(int courseId) {
        if (!courseRepository.existsById(courseId)) {
            throw notFound("Kurs bulunamadı: " + courseId);
        }
        return studentRepository.findByCourseId(courseId).stream()
                .map(this::toResponse).toList();
    }

    @Override
    @Transactional
    public StudentResponse create(StudentRequest request) {
        Student s = new Student();
        apply(s, request);
        return toResponse(studentRepository.save(s));
    }

    @Override
    @Transactional
    public StudentResponse update(int id, StudentRequest request) {
        Student s = studentRepository.findById(id)
                .orElseThrow(() -> notFound("Öğrenci bulunamadı: " + id));
        apply(s, request);
        return toResponse(s); // transaction bitince update atılır
    }

    @Override
    @Transactional
    public void deleteById(int id) {
        if (!studentRepository.existsById(id)) {
            throw notFound("Öğrenci bulunamadı: " + id);
        }
        studentRepository.deleteById(id); // course_student satırlarını DB cascade siler
    }

    private void apply(Student s, StudentRequest r) {
        s.setFirstName(r.firstName());
        s.setLastName(r.lastName());
        s.setEmail(r.email());
    }

    private StudentResponse toResponse(Student s) {
        return new StudentResponse(s.getId(), s.getFirstName(), s.getLastName(), s.getEmail());
    }

    private ResponseStatusException notFound(String message) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, message);
    }
}

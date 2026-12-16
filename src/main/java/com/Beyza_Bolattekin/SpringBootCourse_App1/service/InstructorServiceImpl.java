package com.Beyza_Bolattekin.SpringBootCourse_App1.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.Beyza_Bolattekin.SpringBootCourse_App1.dao.CourseRepository;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dao.InstructorRepository;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.CourseSummary;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.InstructorDetailRequest;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.InstructorRequest;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.InstructorResponse;
import com.Beyza_Bolattekin.SpringBootCourse_App1.entity.Course;
import com.Beyza_Bolattekin.SpringBootCourse_App1.entity.Instructor;
import com.Beyza_Bolattekin.SpringBootCourse_App1.entity.InstructorDetail;

import jakarta.transaction.Transactional;

@Service
public class InstructorServiceImpl implements InstructorService {
    private InstructorRepository instructorRepository;
    private CourseRepository courseRepository;

    InstructorServiceImpl(InstructorRepository theInstructorRepository, CourseRepository theCourseRepository) {
        instructorRepository = theInstructorRepository;
        courseRepository = theCourseRepository;

    }

    @Override
    public List<Instructor> findAll() {
        return instructorRepository.findAll();
    }

    @Override
    public Instructor findById(int id) {
        Optional<Instructor> dbInstructor = instructorRepository.findById(id);
        Instructor tempInstructor = null;
        if (dbInstructor.isPresent()) {
            tempInstructor = dbInstructor.get();
        } else {
            throw new RuntimeException("no instructor found due to given id" + id);
        }
        return tempInstructor;
    }

    @Override
    public Instructor save(InstructorRequest request) {

        Instructor instructor = new Instructor(
                request.getFirstName(),
                request.getLastName(),
                request.getEmail());

        if (request.getInstructorDetail() != null) {

            InstructorDetailRequest detailRequest = request.getInstructorDetail();

            InstructorDetail detail = new InstructorDetail();

            detail.setYoutubeChannel(detailRequest.getYoutubeChannel());
            detail.setHobby(detailRequest.getHobby());

            instructor.setInstructorDetail(detail);
            detail.setInstructor(instructor);
        }

        return instructorRepository.save(instructor);
    }

    @Override
    @Transactional
    public Instructor update(int id, InstructorRequest request) {

        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instructor not found: " + id));

        instructor.setFirstName(request.getFirstName());
        instructor.setLastName(request.getLastName());
        instructor.setEmail(request.getEmail());

        if (request.getInstructorDetail() != null) {

            InstructorDetailRequest detailRequest = request.getInstructorDetail();

            InstructorDetail detail = instructor.getInstructorDetail();

            if (detail == null) {
                detail = new InstructorDetail();
                detail.setInstructor(instructor);
                instructor.setInstructorDetail(detail);
            }

            detail.setYoutubeChannel(detailRequest.getYoutubeChannel());
            detail.setHobby(detailRequest.getHobby());
        }

        return instructor;
    }

    @Transactional
    public InstructorResponse getWithCourses(int id) {
        Instructor i = instructorRepository.findWithDetailAndCourses(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Instructor bulunamadı: " + id));

        InstructorDetail d = i.getInstructorDetail();

        List<CourseSummary> courses = i.getCourses().stream()
                .map(c -> new CourseSummary(c.getId(), c.getTitle()))
                .toList();

        return new InstructorResponse(
                i.getId(), i.getFirstName(), i.getLastName(),
                d == null ? null : d.getHobby(),
                d == null ? null : d.getYoutubeChannel(),
                courses);
    }

    @Override
    @Transactional
    public void deleteById(int id) {
        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "no instructor by given id: " + id));

        List<Course> courses = courseRepository.findByInstructor_Id(id);
        for (Course course : courses) {
            course.setInstructor(null);
        }

        instructorRepository.delete(instructor);
    }
}

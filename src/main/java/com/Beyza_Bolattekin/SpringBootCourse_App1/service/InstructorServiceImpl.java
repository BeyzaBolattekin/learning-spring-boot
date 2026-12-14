package com.Beyza_Bolattekin.SpringBootCourse_App1.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.Beyza_Bolattekin.SpringBootCourse_App1.dao.InstructorRepository;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.InstructorDetailRequest;
import com.Beyza_Bolattekin.SpringBootCourse_App1.dtos.InstructorRequest;
import com.Beyza_Bolattekin.SpringBootCourse_App1.entity.Instructor;
import com.Beyza_Bolattekin.SpringBootCourse_App1.entity.InstructorDetail;

import jakarta.transaction.Transactional;

@Service
public class InstructorServiceImpl implements InstructorService {
    private InstructorRepository instructorRepository;

    InstructorServiceImpl(InstructorRepository theInstructorRepository) {
        instructorRepository = theInstructorRepository;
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

    @Override
    public void deleteById(int id) {
        instructorRepository.deleteById(id);
    }
}

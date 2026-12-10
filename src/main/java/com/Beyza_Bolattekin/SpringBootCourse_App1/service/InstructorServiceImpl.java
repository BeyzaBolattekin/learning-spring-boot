package com.Beyza_Bolattekin.SpringBootCourse_App1.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.Beyza_Bolattekin.SpringBootCourse_App1.dao.InstructorRepository;
import com.Beyza_Bolattekin.SpringBootCourse_App1.entity.Instructor;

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
    public Instructor save(Instructor instructor) {
        return instructorRepository.save(instructor);
    }

    @Override
    public void deleteById(int id) {
        instructorRepository.deleteById(id);
    }
}

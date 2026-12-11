package com.Beyza_Bolattekin.SpringBootCourse_App1.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.Beyza_Bolattekin.SpringBootCourse_App1.dao.InstructorDetailRepository;
import com.Beyza_Bolattekin.SpringBootCourse_App1.entity.Instructor;
import com.Beyza_Bolattekin.SpringBootCourse_App1.entity.InstructorDetail;

@Service
public class InstructorDetailServiceImpl implements InstructorDetailService {

    private InstructorDetailRepository instructorDetailRepository;

    InstructorDetailServiceImpl(InstructorDetailRepository theinstructorDetailRepository) {
        instructorDetailRepository = theinstructorDetailRepository;
    }

    @Override
    public InstructorDetail findById(int id) {
        Optional<InstructorDetail> dbInstructorDetail = instructorDetailRepository.findById(id);
        InstructorDetail tempInstructorDetail = null;
        if (dbInstructorDetail.isPresent()) {
            tempInstructorDetail = dbInstructorDetail.get();
        } else {
            throw new RuntimeException("no instructor detail found due to given id" + id);
        }
        return tempInstructorDetail;
    }

    @Override
    public void deleteById(int id) {

        InstructorDetail detail = instructorDetailRepository
                .findById(id)
                .orElseThrow();

        detail.getInstructor().setInstructorDetail(null);

        instructorDetailRepository.deleteById(id);

    }

}

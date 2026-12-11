package com.Beyza_Bolattekin.SpringBootCourse_App1.service;

import com.Beyza_Bolattekin.SpringBootCourse_App1.entity.InstructorDetail;

public interface InstructorDetailService {
    InstructorDetail findById(int id);

    void deleteById(int id);

}

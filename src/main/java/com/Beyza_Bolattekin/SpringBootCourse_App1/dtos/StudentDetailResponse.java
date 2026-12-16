package com.Beyza_Bolattekin.SpringBootCourse_App1.dtos;

import java.util.List;

public record StudentDetailResponse(
                int id, String firstName, String lastName, String email,
                List<CourseSummary> courses) {
}

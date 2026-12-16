package com.Beyza_Bolattekin.SpringBootCourse_App1.dtos;

import java.util.List;

public record CourseResponse(
                int id,
                String title,
                InstructorSummary instructor,
                List<ReviewResponse> reviews) {
}

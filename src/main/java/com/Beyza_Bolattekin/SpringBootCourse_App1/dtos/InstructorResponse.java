package com.Beyza_Bolattekin.SpringBootCourse_App1.dtos;

import java.util.List;

public record InstructorResponse(
        int id, String firstName, String lastName,
        String hobby, String youtubeChannel,
        List<CourseSummary> courses) {
}

package com.Beyza_Bolattekin.SpringBootCourse_App1.dtos;

public class CourseRequest {

    private String title;
    private Integer instructorId;

    public CourseRequest() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getInstructorId() {
        return instructorId;
    }

    public void setInstructorId(Integer instructorId) {
        this.instructorId = instructorId;
    }
}

package com.Beyza_Bolattekin.SpringBootCourse_App1.dtos;

public class InstructorRequest {

    private String firstName;
    private String lastName;
    private String email;
    private InstructorDetailRequest instructorDetail;

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public InstructorDetailRequest getInstructorDetail() {
        return instructorDetail;
    }

    public void setInstructorDetail(InstructorDetailRequest instructorDetail) {
        this.instructorDetail = instructorDetail;
    }

}

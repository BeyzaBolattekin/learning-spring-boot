package com.Beyza_Bolattekin.SpringBootCourse_App1.dtos;

public class InstructorDetailRequest {

    private String youtubeChannel;
    private String hobby;

    public String getYoutubeChannel() {
        return youtubeChannel;
    }

    public void setYoutubeChannel(String youtubeChannel) {
        this.youtubeChannel = youtubeChannel;
    }

    public String getHobby() {
        return hobby;
    }

    public void setHobby(String hobby) {
        this.hobby = hobby;
    }

}
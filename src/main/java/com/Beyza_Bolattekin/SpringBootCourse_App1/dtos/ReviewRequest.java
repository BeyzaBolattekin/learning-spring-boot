package com.Beyza_Bolattekin.SpringBootCourse_App1.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ReviewRequest(
        @NotBlank @Size(max = 256) String comment) {
}

package com.Project.Course.Service.dto;


import lombok.Data;

@Data
public class CourseDTO {
    private Long id;
    private String code;
    private String title;
    private String description;
    private int credits;
}
package com.hiper.hiper.dto;

import jakarta.validation.constraints.NotBlank;

public class CourseCreateDTO {
    @NotBlank(message = "El nombre del curso es obligatorio")
    private String name;
    private String description;
    private String academicYear;

    public CourseCreateDTO() {}

    public CourseCreateDTO(String name, String description, String academicYear) {
        this.name = name;
        this.description = description;
        this.academicYear = academicYear;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getAcademicYear() { return academicYear; }
    public void setAcademicYear(String academicYear) { this.academicYear = academicYear; }
}

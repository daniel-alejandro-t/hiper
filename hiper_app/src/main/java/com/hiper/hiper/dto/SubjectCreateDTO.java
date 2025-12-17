package com.hiper.hiper.dto;

import jakarta.validation.constraints.NotBlank;

public class SubjectCreateDTO {
    @NotBlank(message = "El nombre de la materia es obligatorio")
    private String name;
    private String description;
    private Integer credits;
    private Long courseId;

    public SubjectCreateDTO() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Integer getCredits() { return credits; }
    public void setCredits(Integer credits) { this.credits = credits; }
    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }
}

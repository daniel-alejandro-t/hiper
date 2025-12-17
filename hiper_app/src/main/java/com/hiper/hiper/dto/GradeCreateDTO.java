package com.hiper.hiper.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public class GradeCreateDTO {
    @NotNull(message = "La calificación es obligatoria")
    @DecimalMin(value = "0.0", message = "La calificación mínima es 0")
    @DecimalMax(value = "10.0", message = "La calificación máxima es 10")
    private Double score;
    private String comments;
    private String evaluationType;
    @NotNull(message = "El ID del estudiante es obligatorio")
    private Long studentId;
    @NotNull(message = "El ID de la materia es obligatorio")
    private Long subjectId;

    public GradeCreateDTO() {}

    public Double getScore() { return score; }
    public void setScore(Double score) { this.score = score; }
    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }
    public String getEvaluationType() { return evaluationType; }
    public void setEvaluationType(String evaluationType) { this.evaluationType = evaluationType; }
    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public Long getSubjectId() { return subjectId; }
    public void setSubjectId(Long subjectId) { this.subjectId = subjectId; }
}

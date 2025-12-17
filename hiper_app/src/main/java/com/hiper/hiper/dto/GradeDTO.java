package com.hiper.hiper.dto;

import java.time.LocalDateTime;

public class GradeDTO {
    private Long id;
    private Double score;
    private String comments;
    private LocalDateTime gradeDate;
    private String evaluationType;
    private Long studentId;
    private String studentName;
    private Long subjectId;
    private String subjectName;

    public GradeDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Double getScore() { return score; }
    public void setScore(Double score) { this.score = score; }
    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }
    public LocalDateTime getGradeDate() { return gradeDate; }
    public void setGradeDate(LocalDateTime gradeDate) { this.gradeDate = gradeDate; }
    public String getEvaluationType() { return evaluationType; }
    public void setEvaluationType(String evaluationType) { this.evaluationType = evaluationType; }
    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public Long getSubjectId() { return subjectId; }
    public void setSubjectId(Long subjectId) { this.subjectId = subjectId; }
    public String getSubjectName() { return subjectName; }
    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }

    public static GradeDTOBuilder builder() { return new GradeDTOBuilder(); }

    public static class GradeDTOBuilder {
        private final GradeDTO dto = new GradeDTO();

        public GradeDTOBuilder id(Long id) { dto.id = id; return this; }
        public GradeDTOBuilder score(Double score) { dto.score = score; return this; }
        public GradeDTOBuilder comments(String comments) { dto.comments = comments; return this; }
        public GradeDTOBuilder gradeDate(LocalDateTime gradeDate) { dto.gradeDate = gradeDate; return this; }
        public GradeDTOBuilder evaluationType(String evaluationType) { dto.evaluationType = evaluationType; return this; }
        public GradeDTOBuilder studentId(Long studentId) { dto.studentId = studentId; return this; }
        public GradeDTOBuilder studentName(String studentName) { dto.studentName = studentName; return this; }
        public GradeDTOBuilder subjectId(Long subjectId) { dto.subjectId = subjectId; return this; }
        public GradeDTOBuilder subjectName(String subjectName) { dto.subjectName = subjectName; return this; }

        public GradeDTO build() { return dto; }
    }
}

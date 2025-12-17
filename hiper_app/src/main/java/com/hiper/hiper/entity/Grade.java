package com.hiper.hiper.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(name = "grades")
public class Grade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "La calificación es obligatoria")
    @DecimalMin(value = "0.0", message = "La calificación mínima es 0")
    @DecimalMax(value = "10.0", message = "La calificación máxima es 10")
    @Column(nullable = false)
    private Double score;

    @Column(length = 500)
    private String comments;

    @Column(name = "grade_date")
    private LocalDateTime gradeDate;

    @Column(name = "evaluation_type")
    private String evaluationType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subject_id", nullable = false)
    private Subject subject;

    public Grade() {}

    public Grade(Long id, Double score, String comments, LocalDateTime gradeDate,
                 String evaluationType, Student student, Subject subject) {
        this.id = id;
        this.score = score;
        this.comments = comments;
        this.gradeDate = gradeDate;
        this.evaluationType = evaluationType;
        this.student = student;
        this.subject = subject;
    }

    @PrePersist
    protected void onCreate() {
        if (gradeDate == null) {
            gradeDate = LocalDateTime.now();
        }
    }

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
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    public Subject getSubject() { return subject; }
    public void setSubject(Subject subject) { this.subject = subject; }

    public static GradeBuilder builder() { return new GradeBuilder(); }

    public static class GradeBuilder {
        private Long id;
        private Double score;
        private String comments;
        private LocalDateTime gradeDate;
        private String evaluationType;
        private Student student;
        private Subject subject;

        public GradeBuilder id(Long id) { this.id = id; return this; }
        public GradeBuilder score(Double score) { this.score = score; return this; }
        public GradeBuilder comments(String comments) { this.comments = comments; return this; }
        public GradeBuilder gradeDate(LocalDateTime gradeDate) { this.gradeDate = gradeDate; return this; }
        public GradeBuilder evaluationType(String evaluationType) { this.evaluationType = evaluationType; return this; }
        public GradeBuilder student(Student student) { this.student = student; return this; }
        public GradeBuilder subject(Subject subject) { this.subject = subject; return this; }
        
        public Grade build() {
            return new Grade(id, score, comments, gradeDate, evaluationType, student, subject);
        }
    }
}

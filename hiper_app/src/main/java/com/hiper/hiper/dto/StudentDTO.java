package com.hiper.hiper.dto;

import java.time.LocalDate;
import java.util.List;

public class StudentDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String fullName;
    private String email;
    private String studentCode;
    private LocalDate birthDate;
    private LocalDate enrollmentDate;
    private Long courseId;
    private String courseName;
    private List<GradeDTO> grades;
    private Double averageScore;

    public StudentDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getStudentCode() { return studentCode; }
    public void setStudentCode(String studentCode) { this.studentCode = studentCode; }
    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
    public LocalDate getEnrollmentDate() { return enrollmentDate; }
    public void setEnrollmentDate(LocalDate enrollmentDate) { this.enrollmentDate = enrollmentDate; }
    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    public List<GradeDTO> getGrades() { return grades; }
    public void setGrades(List<GradeDTO> grades) { this.grades = grades; }
    public Double getAverageScore() { return averageScore; }
    public void setAverageScore(Double averageScore) { this.averageScore = averageScore; }

    public static StudentDTOBuilder builder() { return new StudentDTOBuilder(); }

    public static class StudentDTOBuilder {
        private final StudentDTO dto = new StudentDTO();

        public StudentDTOBuilder id(Long id) { dto.id = id; return this; }
        public StudentDTOBuilder firstName(String firstName) { dto.firstName = firstName; return this; }
        public StudentDTOBuilder lastName(String lastName) { dto.lastName = lastName; return this; }
        public StudentDTOBuilder fullName(String fullName) { dto.fullName = fullName; return this; }
        public StudentDTOBuilder email(String email) { dto.email = email; return this; }
        public StudentDTOBuilder studentCode(String studentCode) { dto.studentCode = studentCode; return this; }
        public StudentDTOBuilder birthDate(LocalDate birthDate) { dto.birthDate = birthDate; return this; }
        public StudentDTOBuilder enrollmentDate(LocalDate enrollmentDate) { dto.enrollmentDate = enrollmentDate; return this; }
        public StudentDTOBuilder courseId(Long courseId) { dto.courseId = courseId; return this; }
        public StudentDTOBuilder courseName(String courseName) { dto.courseName = courseName; return this; }
        public StudentDTOBuilder grades(List<GradeDTO> grades) { dto.grades = grades; return this; }
        public StudentDTOBuilder averageScore(Double averageScore) { dto.averageScore = averageScore; return this; }

        public StudentDTO build() { return dto; }
    }
}

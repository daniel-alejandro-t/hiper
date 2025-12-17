package com.hiper.hiper.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Column(nullable = false)
    private String firstName;

    @NotBlank(message = "El apellido es obligatorio")
    @Column(nullable = false)
    private String lastName;

    @Email(message = "El email debe ser válido")
    @Column(unique = true)
    private String email;

    @Column(name = "student_code", unique = true)
    private String studentCode;

    @Column(name = "birth_date")
    private LocalDate birthDate;

    @Column(name = "enrollment_date")
    private LocalDate enrollmentDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id")
    private Course course;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Grade> grades = new ArrayList<>();

    public Student() {}

    public Student(Long id, String firstName, String lastName, String email, String studentCode,
                   LocalDate birthDate, LocalDate enrollmentDate, Course course) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.studentCode = studentCode;
        this.birthDate = birthDate;
        this.enrollmentDate = enrollmentDate;
        this.course = course;
    }

    public String getFullName() { return firstName + " " + lastName; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getStudentCode() { return studentCode; }
    public void setStudentCode(String studentCode) { this.studentCode = studentCode; }
    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
    public LocalDate getEnrollmentDate() { return enrollmentDate; }
    public void setEnrollmentDate(LocalDate enrollmentDate) { this.enrollmentDate = enrollmentDate; }
    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
    public List<Grade> getGrades() { return grades; }
    public void setGrades(List<Grade> grades) { this.grades = grades; }

    public static StudentBuilder builder() { return new StudentBuilder(); }

    public static class StudentBuilder {
        private Long id;
        private String firstName;
        private String lastName;
        private String email;
        private String studentCode;
        private LocalDate birthDate;
        private LocalDate enrollmentDate;
        private Course course;

        public StudentBuilder id(Long id) { this.id = id; return this; }
        public StudentBuilder firstName(String firstName) { this.firstName = firstName; return this; }
        public StudentBuilder lastName(String lastName) { this.lastName = lastName; return this; }
        public StudentBuilder email(String email) { this.email = email; return this; }
        public StudentBuilder studentCode(String studentCode) { this.studentCode = studentCode; return this; }
        public StudentBuilder birthDate(LocalDate birthDate) { this.birthDate = birthDate; return this; }
        public StudentBuilder enrollmentDate(LocalDate enrollmentDate) { this.enrollmentDate = enrollmentDate; return this; }
        public StudentBuilder course(Course course) { this.course = course; return this; }
        
        public Student build() {
            return new Student(id, firstName, lastName, email, studentCode, birthDate, enrollmentDate, course);
        }
    }
}

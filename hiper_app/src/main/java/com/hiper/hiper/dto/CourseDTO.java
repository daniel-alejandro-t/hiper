package com.hiper.hiper.dto;

import java.util.List;

public class CourseDTO {
    private Long id;
    private String name;
    private String description;
    private String academicYear;
    private int studentCount;
    private int subjectCount;
    private Double courseAverage;
    private List<String> subjectNames;

    public CourseDTO() {}

    public CourseDTO(Long id, String name, String description, String academicYear,
                     int studentCount, int subjectCount, Double courseAverage, List<String> subjectNames) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.academicYear = academicYear;
        this.studentCount = studentCount;
        this.subjectCount = subjectCount;
        this.courseAverage = courseAverage;
        this.subjectNames = subjectNames;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getAcademicYear() { return academicYear; }
    public void setAcademicYear(String academicYear) { this.academicYear = academicYear; }
    public int getStudentCount() { return studentCount; }
    public void setStudentCount(int studentCount) { this.studentCount = studentCount; }
    public int getSubjectCount() { return subjectCount; }
    public void setSubjectCount(int subjectCount) { this.subjectCount = subjectCount; }
    public Double getCourseAverage() { return courseAverage; }
    public void setCourseAverage(Double courseAverage) { this.courseAverage = courseAverage; }
    public List<String> getSubjectNames() { return subjectNames; }
    public void setSubjectNames(List<String> subjectNames) { this.subjectNames = subjectNames; }

    public static CourseDTOBuilder builder() { return new CourseDTOBuilder(); }

    public static class CourseDTOBuilder {
        private Long id;
        private String name;
        private String description;
        private String academicYear;
        private int studentCount;
        private int subjectCount;
        private Double courseAverage;
        private List<String> subjectNames;

        public CourseDTOBuilder id(Long id) { this.id = id; return this; }
        public CourseDTOBuilder name(String name) { this.name = name; return this; }
        public CourseDTOBuilder description(String description) { this.description = description; return this; }
        public CourseDTOBuilder academicYear(String academicYear) { this.academicYear = academicYear; return this; }
        public CourseDTOBuilder studentCount(int studentCount) { this.studentCount = studentCount; return this; }
        public CourseDTOBuilder subjectCount(int subjectCount) { this.subjectCount = subjectCount; return this; }
        public CourseDTOBuilder courseAverage(Double courseAverage) { this.courseAverage = courseAverage; return this; }
        public CourseDTOBuilder subjectNames(List<String> subjectNames) { this.subjectNames = subjectNames; return this; }

        public CourseDTO build() {
            return new CourseDTO(id, name, description, academicYear, studentCount, subjectCount, courseAverage, subjectNames);
        }
    }
}

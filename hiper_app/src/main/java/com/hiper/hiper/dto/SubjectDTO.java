package com.hiper.hiper.dto;

public class SubjectDTO {
    private Long id;
    private String name;
    private String description;
    private Integer credits;
    private Long courseId;
    private String courseName;
    private Double subjectAverage;

    public SubjectDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Integer getCredits() { return credits; }
    public void setCredits(Integer credits) { this.credits = credits; }
    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    public Double getSubjectAverage() { return subjectAverage; }
    public void setSubjectAverage(Double subjectAverage) { this.subjectAverage = subjectAverage; }

    public static SubjectDTOBuilder builder() { return new SubjectDTOBuilder(); }

    public static class SubjectDTOBuilder {
        private final SubjectDTO dto = new SubjectDTO();

        public SubjectDTOBuilder id(Long id) { dto.id = id; return this; }
        public SubjectDTOBuilder name(String name) { dto.name = name; return this; }
        public SubjectDTOBuilder description(String description) { dto.description = description; return this; }
        public SubjectDTOBuilder credits(Integer credits) { dto.credits = credits; return this; }
        public SubjectDTOBuilder courseId(Long courseId) { dto.courseId = courseId; return this; }
        public SubjectDTOBuilder courseName(String courseName) { dto.courseName = courseName; return this; }
        public SubjectDTOBuilder subjectAverage(Double subjectAverage) { dto.subjectAverage = subjectAverage; return this; }

        public SubjectDTO build() { return dto; }
    }
}

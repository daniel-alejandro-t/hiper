package com.hiper.hiper.dto;

import java.util.List;

public class StatisticsDTO {
    private Double generalAverage;
    private int totalStudents;
    private int totalCourses;
    private int totalSubjects;
    private int totalGrades;
    private List<StudentDTO> studentsWithAverages;
    private List<CourseDTO> coursesWithAverages;

    public StatisticsDTO() {}

    public Double getGeneralAverage() { return generalAverage; }
    public void setGeneralAverage(Double generalAverage) { this.generalAverage = generalAverage; }
    public int getTotalStudents() { return totalStudents; }
    public void setTotalStudents(int totalStudents) { this.totalStudents = totalStudents; }
    public int getTotalCourses() { return totalCourses; }
    public void setTotalCourses(int totalCourses) { this.totalCourses = totalCourses; }
    public int getTotalSubjects() { return totalSubjects; }
    public void setTotalSubjects(int totalSubjects) { this.totalSubjects = totalSubjects; }
    public int getTotalGrades() { return totalGrades; }
    public void setTotalGrades(int totalGrades) { this.totalGrades = totalGrades; }
    public List<StudentDTO> getStudentsWithAverages() { return studentsWithAverages; }
    public void setStudentsWithAverages(List<StudentDTO> studentsWithAverages) { this.studentsWithAverages = studentsWithAverages; }
    public List<CourseDTO> getCoursesWithAverages() { return coursesWithAverages; }
    public void setCoursesWithAverages(List<CourseDTO> coursesWithAverages) { this.coursesWithAverages = coursesWithAverages; }

    public static StatisticsDTOBuilder builder() { return new StatisticsDTOBuilder(); }

    public static class StatisticsDTOBuilder {
        private final StatisticsDTO dto = new StatisticsDTO();

        public StatisticsDTOBuilder generalAverage(Double generalAverage) { dto.generalAverage = generalAverage; return this; }
        public StatisticsDTOBuilder totalStudents(int totalStudents) { dto.totalStudents = totalStudents; return this; }
        public StatisticsDTOBuilder totalCourses(int totalCourses) { dto.totalCourses = totalCourses; return this; }
        public StatisticsDTOBuilder totalSubjects(int totalSubjects) { dto.totalSubjects = totalSubjects; return this; }
        public StatisticsDTOBuilder totalGrades(int totalGrades) { dto.totalGrades = totalGrades; return this; }
        public StatisticsDTOBuilder studentsWithAverages(List<StudentDTO> studentsWithAverages) { dto.studentsWithAverages = studentsWithAverages; return this; }
        public StatisticsDTOBuilder coursesWithAverages(List<CourseDTO> coursesWithAverages) { dto.coursesWithAverages = coursesWithAverages; return this; }

        public StatisticsDTO build() { return dto; }
    }
}

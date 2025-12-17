package com.hiper.hiper.service;

import com.hiper.hiper.dto.CourseDTO;
import com.hiper.hiper.dto.StatisticsDTO;
import com.hiper.hiper.dto.StudentDTO;
import com.hiper.hiper.repository.CourseRepository;
import com.hiper.hiper.repository.GradeRepository;
import com.hiper.hiper.repository.StudentRepository;
import com.hiper.hiper.repository.SubjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// Servicio para estadísticas generales del sistema.
 
@Service
@Transactional(readOnly = true)
public class StatisticsService {

    private final StudentService studentService;
    private final CourseService courseService;
    private final GradeRepository gradeRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final SubjectRepository subjectRepository;

    public StatisticsService(StudentService studentService, CourseService courseService, 
                             GradeRepository gradeRepository, StudentRepository studentRepository,
                             CourseRepository courseRepository, SubjectRepository subjectRepository) {
        this.studentService = studentService;
        this.courseService = courseService;
        this.gradeRepository = gradeRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.subjectRepository = subjectRepository;
    }

    /**
     * Obtiene las estadísticas generales del sistema.
     */
    public StatisticsDTO getGeneralStatistics() {
        Double generalAverage = gradeRepository.calculateGeneralAverage();
        List<StudentDTO> studentsWithAverages = studentService.getAllStudents();
        List<CourseDTO> coursesWithAverages = courseService.getAllCourses();

        return StatisticsDTO.builder()
                .generalAverage(generalAverage != null ? Math.round(generalAverage * 100.0) / 100.0 : null)
                .totalStudents((int) studentRepository.count())
                .totalCourses((int) courseRepository.count())
                .totalSubjects((int) subjectRepository.count())
                .totalGrades((int) gradeRepository.count())
                .studentsWithAverages(studentsWithAverages)
                .coursesWithAverages(coursesWithAverages)
                .build();
    }
}

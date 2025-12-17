package com.hiper.hiper.service;

import com.hiper.hiper.dto.CourseCreateDTO;
import com.hiper.hiper.dto.CourseDTO;
import com.hiper.hiper.entity.Course;
import com.hiper.hiper.exception.ResourceNotFoundException;
import com.hiper.hiper.exception.DuplicateResourceException;
import com.hiper.hiper.repository.CourseRepository;
import com.hiper.hiper.repository.GradeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio para la gestión de Cursos.
 */
@Service
@Transactional
public class CourseService {

    private final CourseRepository courseRepository;
    private final GradeRepository gradeRepository;

    public CourseService(CourseRepository courseRepository, GradeRepository gradeRepository) {
        this.courseRepository = courseRepository;
        this.gradeRepository = gradeRepository;
    }

    /**
     * Obtiene todos los cursos.
     */
    @Transactional(readOnly = true)
    public List<CourseDTO> getAllCourses() {
        return courseRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Obtiene un curso por su ID.
     */
    @Transactional(readOnly = true)
    public CourseDTO getCourseById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Curso no encontrado con ID: " + id));
        return convertToDTO(course);
    }

    /**
     * Crea un nuevo curso.
     */
    public CourseDTO createCourse(CourseCreateDTO dto) {
        if (courseRepository.existsByName(dto.getName())) {
            throw new DuplicateResourceException("Ya existe un curso con el nombre: " + dto.getName());
        }

        Course course = Course.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .academicYear(dto.getAcademicYear())
                .build();

        Course savedCourse = courseRepository.save(course);
        return convertToDTO(savedCourse);
    }

    /**
     * Actualiza un curso existente.
     */
    public CourseDTO updateCourse(Long id, CourseCreateDTO dto) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Curso no encontrado con ID: " + id));

        course.setName(dto.getName());
        course.setDescription(dto.getDescription());
        course.setAcademicYear(dto.getAcademicYear());

        Course updatedCourse = courseRepository.save(course);
        return convertToDTO(updatedCourse);
    }

    /**
     * Elimina un curso por su ID.
     */
    public void deleteCourse(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new ResourceNotFoundException("Curso no encontrado con ID: " + id);
        }
        courseRepository.deleteById(id);
    }

    /**
     * Obtiene la entidad Course por ID.
     */
    @Transactional(readOnly = true)
    public Course getCourseEntityById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Curso no encontrado con ID: " + id));
    }

    /**
     * Convierte una entidad Course a DTO.
     */
    private CourseDTO convertToDTO(Course course) {
        Double courseAverage = gradeRepository.calculateAverageByCourseId(course.getId());
        
        List<String> subjectNames = course.getSubjects().stream()
                .map(subject -> subject.getName())
                .collect(Collectors.toList());

        return CourseDTO.builder()
                .id(course.getId())
                .name(course.getName())
                .description(course.getDescription())
                .academicYear(course.getAcademicYear())
                .studentCount(course.getStudents().size())
                .subjectCount(course.getSubjects().size())
                .courseAverage(courseAverage != null ? Math.round(courseAverage * 100.0) / 100.0 : null)
                .subjectNames(subjectNames)
                .build();
    }
}

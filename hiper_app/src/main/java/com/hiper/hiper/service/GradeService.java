package com.hiper.hiper.service;

import com.hiper.hiper.dto.GradeCreateDTO;
import com.hiper.hiper.dto.GradeDTO;
import com.hiper.hiper.dto.GradeUpdateDTO;
import com.hiper.hiper.entity.Grade;
import com.hiper.hiper.entity.Student;
import com.hiper.hiper.entity.Subject;
import com.hiper.hiper.exception.ResourceNotFoundException;
import com.hiper.hiper.repository.GradeRepository;
import com.hiper.hiper.repository.StudentRepository;
import com.hiper.hiper.repository.SubjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio para la gestión de Calificaciones.
 */
@Service
@Transactional
public class GradeService {

    private final GradeRepository gradeRepository;
    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;

    public GradeService(GradeRepository gradeRepository, StudentRepository studentRepository, SubjectRepository subjectRepository) {
        this.gradeRepository = gradeRepository;
        this.studentRepository = studentRepository;
        this.subjectRepository = subjectRepository;
    }

    /**
     * Obtiene todas las calificaciones.
     */
    @Transactional(readOnly = true)
    public List<GradeDTO> getAllGrades() {
        return gradeRepository.findAllWithDetails().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Obtiene una calificación por su ID.
     */
    @Transactional(readOnly = true)
    public GradeDTO getGradeById(Long id) {
        Grade grade = gradeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Calificación no encontrada con ID: " + id));
        return convertToDTO(grade);
    }

    /**
     * Crea una nueva calificación.
     */
    public GradeDTO createGrade(GradeCreateDTO dto) {
        Student student = studentRepository.findById(dto.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException("Estudiante no encontrado con ID: " + dto.getStudentId()));
        
        Subject subject = subjectRepository.findById(dto.getSubjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Materia no encontrada con ID: " + dto.getSubjectId()));

        Grade grade = Grade.builder()
                .score(dto.getScore())
                .comments(dto.getComments())
                .evaluationType(dto.getEvaluationType())
                .student(student)
                .subject(subject)
                .build();

        Grade savedGrade = gradeRepository.save(grade);
        return convertToDTO(savedGrade);
    }

    /**
     * Actualiza una calificación existente.
     * Solo permite modificar score, comments y evaluationType.
     */
    public GradeDTO updateGrade(Long id, GradeUpdateDTO dto) {
        Grade grade = gradeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Calificación no encontrada con ID: " + id));

        grade.setScore(dto.getScore());
        grade.setComments(dto.getComments());
        grade.setEvaluationType(dto.getEvaluationType());

        Grade updatedGrade = gradeRepository.save(grade);
        return convertToDTO(updatedGrade);
    }

    /**
     * Elimina una calificación por su ID.
     */
    public void deleteGrade(Long id) {
        if (!gradeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Calificación no encontrada con ID: " + id);
        }
        gradeRepository.deleteById(id);
    }

    /**
     * Obtiene calificaciones por estudiante.
     */
    @Transactional(readOnly = true)
    public List<GradeDTO> getGradesByStudent(Long studentId) {
        return gradeRepository.findByStudentIdWithDetails(studentId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Obtiene calificaciones por materia.
     */
    @Transactional(readOnly = true)
    public List<GradeDTO> getGradesBySubject(Long subjectId) {
        return gradeRepository.findBySubjectId(subjectId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Calcula el promedio de un estudiante.
     */
    @Transactional(readOnly = true)
    public Double getStudentAverage(Long studentId) {
        if (!studentRepository.existsById(studentId)) {
            throw new ResourceNotFoundException("Estudiante no encontrado con ID: " + studentId);
        }
        Double average = gradeRepository.calculateAverageByStudentId(studentId);
        return average != null ? Math.round(average * 100.0) / 100.0 : null;
    }

    /**
     * Calcula el promedio general de todos los estudiantes.
     */
    @Transactional(readOnly = true)
    public Double getGeneralAverage() {
        Double average = gradeRepository.calculateGeneralAverage();
        return average != null ? Math.round(average * 100.0) / 100.0 : null;
    }

    /**
     * Calcula el promedio de un curso.
     */
    @Transactional(readOnly = true)
    public Double getCourseAverage(Long courseId) {
        Double average = gradeRepository.calculateAverageByCourseId(courseId);
        return average != null ? Math.round(average * 100.0) / 100.0 : null;
    }

    /**
     * Convierte una entidad Grade a DTO.
     */
    private GradeDTO convertToDTO(Grade grade) {
        return GradeDTO.builder()
                .id(grade.getId())
                .score(grade.getScore())
                .comments(grade.getComments())
                .gradeDate(grade.getGradeDate())
                .evaluationType(grade.getEvaluationType())
                .studentId(grade.getStudent().getId())
                .studentName(grade.getStudent().getFullName())
                .subjectId(grade.getSubject().getId())
                .subjectName(grade.getSubject().getName())
                .build();
    }
}

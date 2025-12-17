package com.hiper.hiper.service;

import com.hiper.hiper.dto.SubjectCreateDTO;
import com.hiper.hiper.dto.SubjectDTO;
import com.hiper.hiper.entity.Course;
import com.hiper.hiper.entity.Subject;
import com.hiper.hiper.exception.ResourceNotFoundException;
import com.hiper.hiper.exception.DuplicateResourceException;
import com.hiper.hiper.repository.CourseRepository;
import com.hiper.hiper.repository.GradeRepository;
import com.hiper.hiper.repository.SubjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio para la gestión de Materias.
 */
@Service
@Transactional
public class SubjectService {

    private final SubjectRepository subjectRepository;
    private final CourseRepository courseRepository;
    private final GradeRepository gradeRepository;

    public SubjectService(SubjectRepository subjectRepository, CourseRepository courseRepository, GradeRepository gradeRepository) {
        this.subjectRepository = subjectRepository;
        this.courseRepository = courseRepository;
        this.gradeRepository = gradeRepository;
    }

    /**
     * Obtiene todas las materias.
     */
    @Transactional(readOnly = true)
    public List<SubjectDTO> getAllSubjects() {
        return subjectRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Obtiene una materia por su ID.
     */
    @Transactional(readOnly = true)
    public SubjectDTO getSubjectById(Long id) {
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Materia no encontrada con ID: " + id));
        return convertToDTO(subject);
    }

    /**
     * Crea una nueva materia.
     */
    public SubjectDTO createSubject(SubjectCreateDTO dto) {
        if (subjectRepository.existsByName(dto.getName())) {
            throw new DuplicateResourceException("Ya existe una materia con el nombre: " + dto.getName());
        }

        Subject subject = Subject.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .credits(dto.getCredits())
                .build();

        if (dto.getCourseId() != null) {
            Course course = courseRepository.findById(dto.getCourseId())
                    .orElseThrow(() -> new ResourceNotFoundException("Curso no encontrado con ID: " + dto.getCourseId()));
            subject.setCourse(course);
        }

        Subject savedSubject = subjectRepository.save(subject);
        return convertToDTO(savedSubject);
    }

    /**
     * Actualiza una materia existente.
     */
    public SubjectDTO updateSubject(Long id, SubjectCreateDTO dto) {
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Materia no encontrada con ID: " + id));

        subject.setName(dto.getName());
        subject.setDescription(dto.getDescription());
        subject.setCredits(dto.getCredits());

        if (dto.getCourseId() != null) {
            Course course = courseRepository.findById(dto.getCourseId())
                    .orElseThrow(() -> new ResourceNotFoundException("Curso no encontrado con ID: " + dto.getCourseId()));
            subject.setCourse(course);
        }

        Subject updatedSubject = subjectRepository.save(subject);
        return convertToDTO(updatedSubject);
    }

    /**
     * Elimina una materia por su ID.
     */
    public void deleteSubject(Long id) {
        if (!subjectRepository.existsById(id)) {
            throw new ResourceNotFoundException("Materia no encontrada con ID: " + id);
        }
        subjectRepository.deleteById(id);
    }

    /**
     * Obtiene materias por curso.
     */
    @Transactional(readOnly = true)
    public List<SubjectDTO> getSubjectsByCourse(Long courseId) {
        return subjectRepository.findByCourseId(courseId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Obtiene la entidad Subject por ID.
     */
    @Transactional(readOnly = true)
    public Subject getSubjectEntityById(Long id) {
        return subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Materia no encontrada con ID: " + id));
    }

    /**
     * Convierte una entidad Subject a DTO.
     */
    private SubjectDTO convertToDTO(Subject subject) {
        Double average = gradeRepository.calculateAverageBySubjectId(subject.getId());

        return SubjectDTO.builder()
                .id(subject.getId())
                .name(subject.getName())
                .description(subject.getDescription())
                .credits(subject.getCredits())
                .courseId(subject.getCourse() != null ? subject.getCourse().getId() : null)
                .courseName(subject.getCourse() != null ? subject.getCourse().getName() : null)
                .subjectAverage(average != null ? Math.round(average * 100.0) / 100.0 : null)
                .build();
    }
}

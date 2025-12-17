package com.hiper.hiper.service;

import com.hiper.hiper.dto.GradeDTO;
import com.hiper.hiper.dto.StudentCreateDTO;
import com.hiper.hiper.dto.StudentDTO;
import com.hiper.hiper.entity.Course;
import com.hiper.hiper.entity.Student;
import com.hiper.hiper.exception.ResourceNotFoundException;
import com.hiper.hiper.exception.DuplicateResourceException;
import com.hiper.hiper.repository.CourseRepository;
import com.hiper.hiper.repository.GradeRepository;
import com.hiper.hiper.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio para la gestión de Estudiantes.
 */
@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final GradeRepository gradeRepository;

    public StudentService(StudentRepository studentRepository, CourseRepository courseRepository, GradeRepository gradeRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.gradeRepository = gradeRepository;
    }

    /**
     * Obtiene todos los estudiantes con sus calificaciones.
     */
    @Transactional(readOnly = true)
    public List<StudentDTO> getAllStudents() {
        return studentRepository.findAllWithGrades().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Obtiene un estudiante por su ID.
     */
    @Transactional(readOnly = true)
    public StudentDTO getStudentById(Long id) {
        Student student = studentRepository.findByIdWithGrades(id)
                .orElseThrow(() -> new ResourceNotFoundException("Estudiante no encontrado con ID: " + id));
        return convertToDTO(student);
    }

    /**
     * Crea un nuevo estudiante.
     */
    public StudentDTO createStudent(StudentCreateDTO dto) {
        if (dto.getEmail() != null && studentRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException("Ya existe un estudiante con el email: " + dto.getEmail());
        }
        if (dto.getStudentCode() != null && studentRepository.existsByStudentCode(dto.getStudentCode())) {
            throw new DuplicateResourceException("Ya existe un estudiante con el código: " + dto.getStudentCode());
        }

        Student student = Student.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .studentCode(dto.getStudentCode())
                .birthDate(dto.getBirthDate())
                .enrollmentDate(dto.getEnrollmentDate() != null ? dto.getEnrollmentDate() : LocalDate.now())
                .build();

        if (dto.getCourseId() != null) {
            Course course = courseRepository.findById(dto.getCourseId())
                    .orElseThrow(() -> new ResourceNotFoundException("Curso no encontrado con ID: " + dto.getCourseId()));
            student.setCourse(course);
        }

        Student savedStudent = studentRepository.save(student);
        return convertToDTO(savedStudent);
    }

    /**
     * Elimina un estudiante por su ID.
     */
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Estudiante no encontrado con ID: " + id);
        }
        studentRepository.deleteById(id);
    }

    /**
     * Obtiene estudiantes por curso.
     */
    @Transactional(readOnly = true)
    public List<StudentDTO> getStudentsByCourse(Long courseId) {
        return studentRepository.findByCourseId(courseId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Busca estudiantes por nombre.
     */
    @Transactional(readOnly = true)
    public List<StudentDTO> searchStudentsByName(String name) {
        return studentRepository.findByNameContaining(name).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Obtiene la entidad Student por ID.
     */
    @Transactional(readOnly = true)
    public Student getStudentEntityById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Estudiante no encontrado con ID: " + id));
    }

    /**
     * Convierte una entidad Student a DTO.
     */
    private StudentDTO convertToDTO(Student student) {
        Double average = gradeRepository.calculateAverageByStudentId(student.getId());
        
        List<GradeDTO> gradeDTOs = student.getGrades().stream()
                .map(grade -> GradeDTO.builder()
                        .id(grade.getId())
                        .score(grade.getScore())
                        .comments(grade.getComments())
                        .gradeDate(grade.getGradeDate())
                        .evaluationType(grade.getEvaluationType())
                        .studentId(student.getId())
                        .studentName(student.getFullName())
                        .subjectId(grade.getSubject().getId())
                        .subjectName(grade.getSubject().getName())
                        .build())
                .collect(Collectors.toList());

        return StudentDTO.builder()
                .id(student.getId())
                .firstName(student.getFirstName())
                .lastName(student.getLastName())
                .fullName(student.getFullName())
                .email(student.getEmail())
                .studentCode(student.getStudentCode())
                .birthDate(student.getBirthDate())
                .enrollmentDate(student.getEnrollmentDate())
                .courseId(student.getCourse() != null ? student.getCourse().getId() : null)
                .courseName(student.getCourse() != null ? student.getCourse().getName() : null)
                .grades(gradeDTOs)
                .averageScore(average != null ? Math.round(average * 100.0) / 100.0 : null)
                .build();
    }
}

package com.hiper.hiper.config;

import com.hiper.hiper.entity.Course;
import com.hiper.hiper.entity.Grade;
import com.hiper.hiper.entity.Student;
import com.hiper.hiper.entity.Subject;
import com.hiper.hiper.repository.CourseRepository;
import com.hiper.hiper.repository.GradeRepository;
import com.hiper.hiper.repository.StudentRepository;
import com.hiper.hiper.repository.SubjectRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/**
 * Configuración para cargar datos iniciales de prueba.
 */
@Configuration
public class DataInitializer {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    @Bean
    CommandLineRunner initDatabase(
            CourseRepository courseRepository,
            SubjectRepository subjectRepository,
            StudentRepository studentRepository,
            GradeRepository gradeRepository) {
        
        return args -> {
            // Verificar si ya hay datos
            if (courseRepository.count() > 0) {
                log.info("La base de datos ya contiene datos. Omitiendo inicialización.");
                return;
            }

            log.info("Inicializando datos de prueba...");

            // Crear cursos
            Course course1 = courseRepository.save(Course.builder()
                    .name("Ingeniería en Sistemas")
                    .description("Carrera de Ingeniería en Sistemas Computacionales")
                    .academicYear("2024-2025")
                    .build());

            Course course2 = courseRepository.save(Course.builder()
                    .name("Ingeniería Industrial")
                    .description("Carrera de Ingeniería Industrial")
                    .academicYear("2024-2025")
                    .build());

            log.info("Cursos creados: {}, {}", course1.getName(), course2.getName());

            // Crear materias para el curso 1
            List<Subject> subjectsCourse1 = Arrays.asList(
                    Subject.builder().name("Programación Orientada a Objetos").description("Fundamentos de POO con Java").credits(6).course(course1).build(),
                    Subject.builder().name("Bases de Datos").description("Diseño y administración de bases de datos").credits(6).course(course1).build(),
                    Subject.builder().name("Estructuras de Datos").description("Estructuras de datos y algoritmos").credits(5).course(course1).build(),
                    Subject.builder().name("Redes de Computadoras").description("Fundamentos de redes y comunicaciones").credits(5).course(course1).build(),
                    Subject.builder().name("Ingeniería de Software").description("Metodologías de desarrollo de software").credits(6).course(course1).build(),
                    Subject.builder().name("Matemáticas Discretas").description("Lógica y matemáticas para computación").credits(4).course(course1).build()
            );
            subjectRepository.saveAll(subjectsCourse1);

            // Crear materias para el curso 2
            List<Subject> subjectsCourse2 = Arrays.asList(
                    Subject.builder().name("Investigación de Operaciones").description("Optimización y modelos matemáticos").credits(5).course(course2).build(),
                    Subject.builder().name("Control de Calidad").description("Gestión y control de calidad").credits(5).course(course2).build(),
                    Subject.builder().name("Logística").description("Cadena de suministro y logística").credits(5).course(course2).build(),
                    Subject.builder().name("Ergonomía").description("Diseño ergonómico de espacios de trabajo").credits(4).course(course2).build(),
                    Subject.builder().name("Gestión de Proyectos").description("Administración y gestión de proyectos").credits(5).course(course2).build()
            );
            subjectRepository.saveAll(subjectsCourse2);

            log.info("Materias creadas para ambos cursos");

            // Crear estudiantes para el curso 1
            List<Student> studentsCourse1 = Arrays.asList(
                    Student.builder().firstName("Juan").lastName("García López").email("juan.garcia@email.com").studentCode("SIS001").birthDate(LocalDate.of(2000, 5, 15)).enrollmentDate(LocalDate.of(2022, 8, 15)).course(course1).build(),
                    Student.builder().firstName("María").lastName("Rodríguez Pérez").email("maria.rodriguez@email.com").studentCode("SIS002").birthDate(LocalDate.of(2001, 3, 22)).enrollmentDate(LocalDate.of(2022, 8, 15)).course(course1).build(),
                    Student.builder().firstName("Carlos").lastName("Martínez Sánchez").email("carlos.martinez@email.com").studentCode("SIS003").birthDate(LocalDate.of(2000, 11, 8)).enrollmentDate(LocalDate.of(2022, 8, 15)).course(course1).build(),
                    Student.builder().firstName("Ana").lastName("López Hernández").email("ana.lopez@email.com").studentCode("SIS004").birthDate(LocalDate.of(2001, 7, 30)).enrollmentDate(LocalDate.of(2022, 8, 15)).course(course1).build(),
                    Student.builder().firstName("Pedro").lastName("González Ramírez").email("pedro.gonzalez@email.com").studentCode("SIS005").birthDate(LocalDate.of(2000, 1, 12)).enrollmentDate(LocalDate.of(2022, 8, 15)).course(course1).build()
            );
            studentRepository.saveAll(studentsCourse1);

            // Crear estudiantes para el curso 2
            List<Student> studentsCourse2 = Arrays.asList(
                    Student.builder().firstName("Laura").lastName("Fernández Torres").email("laura.fernandez@email.com").studentCode("IND001").birthDate(LocalDate.of(2000, 9, 5)).enrollmentDate(LocalDate.of(2022, 8, 15)).course(course2).build(),
                    Student.builder().firstName("Diego").lastName("Ruiz Morales").email("diego.ruiz@email.com").studentCode("IND002").birthDate(LocalDate.of(2001, 2, 18)).enrollmentDate(LocalDate.of(2022, 8, 15)).course(course2).build(),
                    Student.builder().firstName("Sofía").lastName("Jiménez Castro").email("sofia.jimenez@email.com").studentCode("IND003").birthDate(LocalDate.of(2000, 12, 25)).enrollmentDate(LocalDate.of(2022, 8, 15)).course(course2).build()
            );
            studentRepository.saveAll(studentsCourse2);

            log.info("Estudiantes creados para ambos cursos");

            // Crear calificaciones para estudiantes del curso 1 (mínimo 5 materias por estudiante)
            Random random = new Random(42); // Semilla fija para reproducibilidad
            
            for (Student student : studentsCourse1) {
                for (Subject subject : subjectsCourse1) {
                    // Generar calificación aleatoria entre 6.0 y 10.0
                    double score = 6.0 + (random.nextDouble() * 4.0);
                    score = Math.round(score * 10.0) / 10.0; // Redondear a 1 decimal
                    
                    Grade grade = Grade.builder()
                            .score(score)
                            .comments("Evaluación de " + subject.getName())
                            .evaluationType("EXAMEN")
                            .student(student)
                            .subject(subject)
                            .build();
                    gradeRepository.save(grade);
                }
            }

            // Crear calificaciones para estudiantes del curso 2
            for (Student student : studentsCourse2) {
                for (Subject subject : subjectsCourse2) {
                    double score = 6.0 + (random.nextDouble() * 4.0);
                    score = Math.round(score * 10.0) / 10.0;
                    
                    Grade grade = Grade.builder()
                            .score(score)
                            .comments("Evaluación de " + subject.getName())
                            .evaluationType("EXAMEN")
                            .student(student)
                            .subject(subject)
                            .build();
                    gradeRepository.save(grade);
                }
            }

            log.info("Calificaciones creadas para todos los estudiantes");
            log.info("=== Datos de prueba inicializados exitosamente ===");
            log.info("Total cursos: {}", courseRepository.count());
            log.info("Total materias: {}", subjectRepository.count());
            log.info("Total estudiantes: {}", studentRepository.count());
            log.info("Total calificaciones: {}", gradeRepository.count());
        };
    }
}

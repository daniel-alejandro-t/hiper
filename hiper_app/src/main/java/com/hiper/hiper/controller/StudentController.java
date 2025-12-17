package com.hiper.hiper.controller;

import com.hiper.hiper.dto.StudentCreateDTO;
import com.hiper.hiper.dto.StudentDTO;
import com.hiper.hiper.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de Estudiantes.
 */
@RestController
@RequestMapping("/api/students")
@Tag(name = "Estudiantes", description = "API para gestión de estudiantes")
@CrossOrigin(origins = "*")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    @Operation(summary = "Obtener todos los estudiantes", 
               description = "Retorna una lista de todos los estudiantes con sus calificaciones y promedios")
    @ApiResponse(responseCode = "200", description = "Lista de estudiantes obtenida exitosamente")
    public ResponseEntity<List<StudentDTO>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener estudiante por ID", 
               description = "Retorna un estudiante específico con sus calificaciones y promedio")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Estudiante encontrado"),
            @ApiResponse(responseCode = "404", description = "Estudiante no encontrado")
    })
    public ResponseEntity<StudentDTO> getStudentById(
            @Parameter(description = "ID del estudiante") @PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @PostMapping
    @Operation(summary = "Crear nuevo estudiante", description = "Crea un nuevo estudiante en el sistema")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Estudiante creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "409", description = "Ya existe un estudiante con ese email o código")
    })
    public ResponseEntity<StudentDTO> createStudent(
            @Valid @RequestBody StudentCreateDTO dto) {
        StudentDTO created = studentService.createStudent(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar estudiante", description = "Elimina un estudiante del sistema")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Estudiante eliminado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Estudiante no encontrado")
    })
    public ResponseEntity<Void> deleteStudent(
            @Parameter(description = "ID del estudiante") @PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/course/{courseId}")
    @Operation(summary = "Obtener estudiantes por curso", 
               description = "Retorna todos los estudiantes de un curso específico")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de estudiantes del curso")
    })
    public ResponseEntity<List<StudentDTO>> getStudentsByCourse(
            @Parameter(description = "ID del curso") @PathVariable Long courseId) {
        return ResponseEntity.ok(studentService.getStudentsByCourse(courseId));
    }

    @GetMapping("/search")
    @Operation(summary = "Buscar estudiantes por nombre", 
               description = "Busca estudiantes cuyo nombre o apellido contenga el texto proporcionado")
    @ApiResponse(responseCode = "200", description = "Resultados de búsqueda")
    public ResponseEntity<List<StudentDTO>> searchStudents(
            @Parameter(description = "Texto a buscar") @RequestParam String name) {
        return ResponseEntity.ok(studentService.searchStudentsByName(name));
    }
}

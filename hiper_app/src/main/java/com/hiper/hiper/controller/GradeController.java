package com.hiper.hiper.controller;

import com.hiper.hiper.dto.GradeCreateDTO;
import com.hiper.hiper.dto.GradeDTO;
import com.hiper.hiper.dto.GradeUpdateDTO;
import com.hiper.hiper.service.GradeService;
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
import java.util.Map;

/**
 * Controlador REST para la gestión de Calificaciones.
 */
@RestController
@RequestMapping("/api/grades")
@Tag(name = "Calificaciones", description = "API para gestión de calificaciones")
@CrossOrigin(origins = "*")
public class GradeController {

    private final GradeService gradeService;

    public GradeController(GradeService gradeService) {
        this.gradeService = gradeService;
    }

    @GetMapping
    @Operation(summary = "Obtener todas las calificaciones", 
               description = "Retorna una lista de todas las calificaciones registradas")
    @ApiResponse(responseCode = "200", description = "Lista de calificaciones obtenida exitosamente")
    public ResponseEntity<List<GradeDTO>> getAllGrades() {
        return ResponseEntity.ok(gradeService.getAllGrades());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener calificación por ID", description = "Retorna una calificación específica por su ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Calificación encontrada"),
            @ApiResponse(responseCode = "404", description = "Calificación no encontrada")
    })
    public ResponseEntity<GradeDTO> getGradeById(
            @Parameter(description = "ID de la calificación") @PathVariable Long id) {
        return ResponseEntity.ok(gradeService.getGradeById(id));
    }

    @PostMapping
    @Operation(summary = "Crear nueva calificación", description = "Crea una nueva calificación para un estudiante en una materia")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Calificación creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "404", description = "Estudiante o materia no encontrados")
    })
    public ResponseEntity<GradeDTO> createGrade(
            @Valid @RequestBody GradeCreateDTO dto) {
        GradeDTO created = gradeService.createGrade(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar calificación", 
               description = "Actualiza una calificación existente. Solo permite modificar score, comments y evaluationType")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Calificación actualizada exitosamente"),
            @ApiResponse(responseCode = "404", description = "Calificación no encontrada"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    public ResponseEntity<GradeDTO> updateGrade(
            @Parameter(description = "ID de la calificación") @PathVariable Long id,
            @Valid @RequestBody GradeUpdateDTO dto) {
        return ResponseEntity.ok(gradeService.updateGrade(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar calificación", description = "Elimina una calificación del sistema")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Calificación eliminada exitosamente"),
            @ApiResponse(responseCode = "404", description = "Calificación no encontrada")
    })
    public ResponseEntity<Void> deleteGrade(
            @Parameter(description = "ID de la calificación") @PathVariable Long id) {
        gradeService.deleteGrade(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/student/{studentId}")
    @Operation(summary = "Obtener calificaciones por estudiante", 
               description = "Retorna todas las calificaciones de un estudiante específico")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de calificaciones del estudiante")
    })
    public ResponseEntity<List<GradeDTO>> getGradesByStudent(
            @Parameter(description = "ID del estudiante") @PathVariable Long studentId) {
        return ResponseEntity.ok(gradeService.getGradesByStudent(studentId));
    }

    @GetMapping("/subject/{subjectId}")
    @Operation(summary = "Obtener calificaciones por materia", 
               description = "Retorna todas las calificaciones de una materia específica")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de calificaciones de la materia")
    })
    public ResponseEntity<List<GradeDTO>> getGradesBySubject(
            @Parameter(description = "ID de la materia") @PathVariable Long subjectId) {
        return ResponseEntity.ok(gradeService.getGradesBySubject(subjectId));
    }

    @GetMapping("/student/{studentId}/average")
    @Operation(summary = "Obtener promedio de estudiante", 
               description = "Calcula y retorna el promedio de calificaciones de un estudiante")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Promedio calculado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Estudiante no encontrado")
    })
    public ResponseEntity<Map<String, Object>> getStudentAverage(
            @Parameter(description = "ID del estudiante") @PathVariable Long studentId) {
        Double average = gradeService.getStudentAverage(studentId);
        return ResponseEntity.ok(Map.of(
                "studentId", studentId,
                "average", average != null ? average : "Sin calificaciones"
        ));
    }

    @GetMapping("/general-average")
    @Operation(summary = "Obtener promedio general", 
               description = "Calcula y retorna el promedio general de todos los estudiantes (total del curso)")
    @ApiResponse(responseCode = "200", description = "Promedio general calculado exitosamente")
    public ResponseEntity<Map<String, Object>> getGeneralAverage() {
        Double average = gradeService.getGeneralAverage();
        return ResponseEntity.ok(Map.of(
                "generalAverage", average != null ? average : "Sin calificaciones registradas"
        ));
    }

    @GetMapping("/course/{courseId}/average")
    @Operation(summary = "Obtener promedio de curso", 
               description = "Calcula y retorna el promedio de calificaciones de un curso específico")
    @ApiResponse(responseCode = "200", description = "Promedio del curso calculado exitosamente")
    public ResponseEntity<Map<String, Object>> getCourseAverage(
            @Parameter(description = "ID del curso") @PathVariable Long courseId) {
        Double average = gradeService.getCourseAverage(courseId);
        return ResponseEntity.ok(Map.of(
                "courseId", courseId,
                "average", average != null ? average : "Sin calificaciones"
        ));
    }
}

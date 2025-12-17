package com.hiper.hiper.controller;

import com.hiper.hiper.dto.SubjectCreateDTO;
import com.hiper.hiper.dto.SubjectDTO;
import com.hiper.hiper.service.SubjectService;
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
 * Controlador REST para la gestión de Materias/Asignaturas.
 */
@RestController
@RequestMapping("/api/subjects")
@Tag(name = "Materias", description = "API para gestión de materias/asignaturas")
@CrossOrigin(origins = "*")
public class SubjectController {

    private final SubjectService subjectService;

    public SubjectController(SubjectService subjectService) {
        this.subjectService = subjectService;
    }

    @GetMapping
    @Operation(summary = "Obtener todas las materias", description = "Retorna una lista de todas las materias")
    @ApiResponse(responseCode = "200", description = "Lista de materias obtenida exitosamente")
    public ResponseEntity<List<SubjectDTO>> getAllSubjects() {
        return ResponseEntity.ok(subjectService.getAllSubjects());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener materia por ID", description = "Retorna una materia específica por su ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Materia encontrada"),
            @ApiResponse(responseCode = "404", description = "Materia no encontrada")
    })
    public ResponseEntity<SubjectDTO> getSubjectById(
            @Parameter(description = "ID de la materia") @PathVariable Long id) {
        return ResponseEntity.ok(subjectService.getSubjectById(id));
    }

    @PostMapping
    @Operation(summary = "Crear nueva materia", description = "Crea una nueva materia en el sistema")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Materia creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "409", description = "Ya existe una materia con ese nombre")
    })
    public ResponseEntity<SubjectDTO> createSubject(
            @Valid @RequestBody SubjectCreateDTO dto) {
        SubjectDTO created = subjectService.createSubject(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar materia", description = "Actualiza la información de una materia existente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Materia actualizada exitosamente"),
            @ApiResponse(responseCode = "404", description = "Materia no encontrada"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    public ResponseEntity<SubjectDTO> updateSubject(
            @Parameter(description = "ID de la materia") @PathVariable Long id,
            @Valid @RequestBody SubjectCreateDTO dto) {
        return ResponseEntity.ok(subjectService.updateSubject(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar materia", description = "Elimina una materia del sistema")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Materia eliminada exitosamente"),
            @ApiResponse(responseCode = "404", description = "Materia no encontrada")
    })
    public ResponseEntity<Void> deleteSubject(
            @Parameter(description = "ID de la materia") @PathVariable Long id) {
        subjectService.deleteSubject(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/course/{courseId}")
    @Operation(summary = "Obtener materias por curso", description = "Retorna todas las materias de un curso específico")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de materias del curso")
    })
    public ResponseEntity<List<SubjectDTO>> getSubjectsByCourse(
            @Parameter(description = "ID del curso") @PathVariable Long courseId) {
        return ResponseEntity.ok(subjectService.getSubjectsByCourse(courseId));
    }
}

package com.hiper.hiper.controller;

import com.hiper.hiper.dto.StatisticsDTO;
import com.hiper.hiper.service.StatisticsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST para estadísticas generales.
 */
@RestController
@RequestMapping("/api/statistics")
@Tag(name = "Estadísticas", description = "API para obtener estadísticas generales del sistema")
@CrossOrigin(origins = "*")
public class StatisticsController {

    private final StatisticsService statisticsService;

    public StatisticsController(StatisticsService statisticsService) {
        this.statisticsService = statisticsService;
    }

    @GetMapping
    @Operation(summary = "Obtener estadísticas generales", 
               description = "Retorna estadísticas generales incluyendo promedio general, total de estudiantes, cursos, materias y calificaciones")
    @ApiResponse(responseCode = "200", description = "Estadísticas obtenidas exitosamente")
    public ResponseEntity<StatisticsDTO> getGeneralStatistics() {
        return ResponseEntity.ok(statisticsService.getGeneralStatistics());
    }
}

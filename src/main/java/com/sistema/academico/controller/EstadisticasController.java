package com.sistema.academico.controller;

import com.sistema.academico.service.EstadisticasService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/estadisticas")
public class EstadisticasController {
    
    private final EstadisticasService estadisticasService;
    
    public EstadisticasController(EstadisticasService estadisticasService) {
        this.estadisticasService = estadisticasService;
    }
    
    @GetMapping
    public Map<String, Integer> obtenerEstadisticas() {
        Map<String, Integer> estadisticas = new HashMap<>();
        estadisticas.put("consultasAprendices", estadisticasService.getTotalConsultasAprendices());
        estadisticas.put("consultasInstructores", estadisticasService.getTotalConsultasInstructores());
        estadisticas.put("consultasProgramas", estadisticasService.getTotalConsultasProgramas());
        estadisticas.put("totalConsultas", estadisticasService.getTotalConsultasGenerales());
        return estadisticas;
    }
}
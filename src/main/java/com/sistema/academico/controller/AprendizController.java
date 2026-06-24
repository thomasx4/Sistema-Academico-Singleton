package com.sistema.academico.controller;

import com.sistema.academico.service.EstadisticasService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/aprendices")
public class AprendizController {
    
    private final EstadisticasService estadisticasService;
    
    public AprendizController(EstadisticasService estadisticasService) {
        this.estadisticasService = estadisticasService;
    }
    
    @GetMapping
    public String listarAprendices() {
        estadisticasService.incrementarConsultasAprendices();
        return "Listado de aprendices: Juan, María, Carlos, Ana";
    }
}
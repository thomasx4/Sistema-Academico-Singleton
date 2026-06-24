package com.sistema.academico.controller;

import com.sistema.academico.service.EstadisticasService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/programas")
public class ProgramaController {
    
    private final EstadisticasService estadisticasService;
    
    public ProgramaController(EstadisticasService estadisticasService) {
        this.estadisticasService = estadisticasService;
    }
    
    @GetMapping
    public String listarProgramas() {
        estadisticasService.incrementarConsultasProgramas();
        return "Programas de formación: Desarrollo Web, Análisis de Datos, Ciberseguridad, IA";
    }
}
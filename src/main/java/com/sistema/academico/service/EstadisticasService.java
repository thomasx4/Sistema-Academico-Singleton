package com.sistema.academico.service;

import org.springframework.stereotype.Service;

@Service
public class EstadisticasService {
    
    private int totalConsultasAprendices = 0;
    private int totalConsultasInstructores = 0;
    private int totalConsultasProgramas = 0;
    private int totalConsultasGenerales = 0;
    
    public EstadisticasService() {
        System.out.println("Instancia de EstadisticasService creada: " + this.hashCode());
    }
    
    public void incrementarConsultasAprendices() {
        totalConsultasAprendices++;
        totalConsultasGenerales++;
    }
    
    public void incrementarConsultasInstructores() {
        totalConsultasInstructores++;
        totalConsultasGenerales++;
    }
    
    public void incrementarConsultasProgramas() {
        totalConsultasProgramas++;
        totalConsultasGenerales++;
    }
    
    public int getTotalConsultasAprendices() {
        return totalConsultasAprendices;
    }
    
    public int getTotalConsultasInstructores() {
        return totalConsultasInstructores;
    }
    
    public int getTotalConsultasProgramas() {
        return totalConsultasProgramas;
    }
    
    public int getTotalConsultasGenerales() {
        return totalConsultasGenerales;
    }
}
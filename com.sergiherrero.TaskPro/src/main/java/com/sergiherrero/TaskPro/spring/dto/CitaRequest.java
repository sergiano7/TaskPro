package com.sergiherrero.TaskPro.spring.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CitaRequest {
    private Long clienteId;
    private Long barberoId;
    private Long servicioId;
    private LocalDateTime fechaHora;
    private String notas;
}

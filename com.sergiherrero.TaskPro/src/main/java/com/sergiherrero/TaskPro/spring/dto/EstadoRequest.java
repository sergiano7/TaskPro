package com.sergiherrero.TaskPro.spring.dto;

import com.sergiherrero.TaskPro.spring.entities.EstadoCita;
import lombok.Data;

@Data
public class EstadoRequest {
    private EstadoCita estado;
}

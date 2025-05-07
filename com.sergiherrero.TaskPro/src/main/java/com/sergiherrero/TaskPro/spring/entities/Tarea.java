package com.sergiherrero.TaskPro.spring.entities;

import java.time.LocalDateTime;
import java.util.Objects;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "tareas")
public class Tarea {
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long tareaID;
    private String nombre;
    private String descripcion;

		@ManyToOne
		@JoinColumn(name = "usuario_id",nullable = true) // Reemplaza "usuario_id" con el nombre correcto de la columna en tu base de datos
		private Usuario usuario;

		private LocalDateTime diaHora;
    
}

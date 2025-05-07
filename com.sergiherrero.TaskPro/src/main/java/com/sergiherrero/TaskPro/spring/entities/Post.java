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
@Table(name = "publicaciones")
public class Post {

    @Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long postID;
		@ManyToOne
		@JoinColumn(name = "habito_id", nullable = false) // Especifica la clave foránea
		private Habito habito;

		@ManyToOne
		@JoinColumn(name = "usuario_id", nullable = false) // Especifica la clave foránea
		private Usuario usuario;
		private String imagen;
    private String descripcion;
    private LocalDateTime fecha;
	
    
}
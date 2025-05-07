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
@Table(name = "registro_habitos")
public class RegistroHabito {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long registroID;

	@ManyToOne
	@JoinColumn(name = "habito_id", nullable = false) // Clave foránea que apunta a Habito
	private Habito habito;

	private LocalDateTime fechaCumplimiento;
	private String usuarioID;
	private boolean realizado;

	@Override
	public int hashCode() {
		return Objects.hash(fechaCumplimiento, habito, realizado, registroID, usuarioID);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null || getClass() != obj.getClass())
			return false;
		RegistroHabito other = (RegistroHabito) obj;
		return Objects.equals(fechaCumplimiento, other.fechaCumplimiento) &&
			Objects.equals(habito, other.habito) &&
			realizado == other.realizado &&
			Objects.equals(registroID, other.registroID) &&
			Objects.equals(usuarioID, other.usuarioID);
	}
}
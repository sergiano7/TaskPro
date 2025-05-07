package com.sergiherrero.TaskPro.spring.entities;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "habitos")
public class Habito {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long habitoID;
	private String nombre;
	private String tipoFrecuencia;
	@ElementCollection
	@CollectionTable(name = "detalles_frecuencia", joinColumns = @JoinColumn(name = "habito_id"))
	@Column(name = "detalle")
	private List<String> detallesFrecuencia = new ArrayList<>();

	private String fechaInicio = null;
	private String fechaFin = null;

	@ManyToOne
	@JoinColumn(name = "usuario_id", nullable = false) // Clave foránea
	@JsonIgnore
	private Usuario usuario;

	@OneToMany(mappedBy = "habito", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<RegistroHabito> registros = new ArrayList<>();

	// Método para agregar un registro al hábito
	public void addRegistro(RegistroHabito registroHabito) {
		registros.add(registroHabito);
		registroHabito.setHabito(this);
	}

	// Método para eliminar un registro del hábito
	public void removeRegistro(RegistroHabito registroHabito) {
		registros.remove(registroHabito);
		registroHabito.setHabito(null);
	}

	@Override
	public int hashCode() {
		return Objects.hash(habitoID, nombre, tipoFrecuencia, detallesFrecuencia, usuario);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null || getClass() != obj.getClass()) return false;
		Habito other = (Habito) obj;
		return Objects.equals(habitoID, other.habitoID) &&
			Objects.equals(nombre, other.nombre) &&
			Objects.equals(tipoFrecuencia, other.tipoFrecuencia) &&
			Objects.equals(detallesFrecuencia, other.detallesFrecuencia) &&
			Objects.equals(usuario, other.usuario);
	}

}
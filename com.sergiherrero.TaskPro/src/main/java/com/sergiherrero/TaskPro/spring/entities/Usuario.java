package com.sergiherrero.TaskPro.spring.entities;

import java.time.LocalDateTime;
import java.util.*;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

@Getter
@Setter
@Entity
@Table(name = "usuarios")
public class Usuario implements UserDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long usuarioID;

	private String nombre;
	private String apellidos;
	private LocalDateTime fechaRegistro;
	private String nombreUsuario;
	private String contrasena;
	private String correo;
	private boolean perfilPublicoPrivado;

	@OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonIgnore
	private List<Post> posts;


	@OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonIgnore
	private List<Tarea> tareas = new ArrayList<>();

	@OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonIgnore
	private List<Habito> habitos = new ArrayList<>();

	// Usuarios que siguen al usuario actual
	@ManyToMany
	@JoinTable(
		name = "seguidores", // Nombre de la tabla de unión
		joinColumns = @JoinColumn(name = "usuario_id", referencedColumnName = "usuarioID"), // Usuario actual (quien es seguido)
		inverseJoinColumns = @JoinColumn(name = "seguidor_id", referencedColumnName = "usuarioID") // El seguidor
	)
	@JsonIgnore
	private Set<Usuario> seguidores = new HashSet<>();

	// Usuarios que el usuario actual sigue
	@ManyToMany
	@JoinTable(
		name = "seguidores", // Apunta a la misma tabla de unión
		joinColumns = @JoinColumn(name = "seguidor_id", referencedColumnName = "usuarioID"), // El seguidor (usuario actual)
		inverseJoinColumns = @JoinColumn(name = "usuario_id", referencedColumnName = "usuarioID") // Quien es seguido
	)
	@JsonIgnore
	private Set<Usuario> seguidos = new HashSet<>();

	// Métodos para manejar la relación bidireccional
	public void addHabito(Habito habito) {
		habitos.add(habito);
		habito.setUsuario(this);
	}

	public void removeHabito(Habito habito) {
		habitos.remove(habito);
		habito.setUsuario(null);
	}

	public void addPost(Post post) {
		posts.add(post);
		post.setUsuario(this);
	}

	public void removePost(Post post) {
		posts.remove(post);
		post.setUsuario(null);
	}

	public void addTarea(Tarea tarea) {
		tareas.add(tarea);
		tarea.setUsuario(this);
	}

	public void removeTarea(Tarea tarea) {
		tareas.remove(tarea);
		tarea.setUsuario(null);
	}
	@Override
	public int hashCode() {
		return Objects.hash(usuarioID);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof Usuario other))
			return false;
		return Objects.equals(usuarioID, other.usuarioID);
	}

	@Override
	@JsonIgnore
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return List.of();
	}

	@Override
	@JsonIgnore
	public String getPassword() {
		return contrasena;
	}

	@Override
	@JsonIgnore
	public String getUsername() {
		return nombreUsuario;
	}

	@Override
	@JsonIgnore
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	@JsonIgnore
	public boolean isAccountNonLocked() {
		return true;
	}

	@Override
	@JsonIgnore
	public boolean isCredentialsNonExpired() {
		return true;
	}

	@Override
	@JsonIgnore
	public boolean isEnabled() {
		return true;
	}
}

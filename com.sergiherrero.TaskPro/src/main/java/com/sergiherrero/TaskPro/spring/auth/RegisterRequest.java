package com.sergiherrero.TaskPro.spring.auth;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {
  String nombre;
  String apellidos;
  LocalDateTime fechaRegistro = LocalDateTime.now();
  String nombreUsuario;
  String contrasena;
  String correo;
  boolean perfilPublicoPrivado;
}

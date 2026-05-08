package com.sergiherrero.TaskPro.spring.auth;

import com.sergiherrero.TaskPro.spring.entities.RolUsuario;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {
    String nombre;
    String apellidos;
    String nombreUsuario;
    String contrasena;
    String correo;
    RolUsuario rol;
}

package com.sergiherrero.TaskPro.spring.services;

import com.sergiherrero.TaskPro.spring.auth.AuthResponse;
import com.sergiherrero.TaskPro.spring.auth.LoginRequest;
import com.sergiherrero.TaskPro.spring.auth.RegisterRequest;
import com.sergiherrero.TaskPro.spring.entities.RolUsuario;
import com.sergiherrero.TaskPro.spring.entities.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthService {

    @Autowired
    private final UsuarioServiceImpl usuarioService = new UsuarioServiceImpl();

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private final JwtService jwtService = new JwtService();
    private final AuthenticationManager authenticationManager;

    public AuthResponse login(LoginRequest loginRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));
        UserDetails user = usuarioService.findByUsername(loginRequest.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException(loginRequest.getUsername()));
        return AuthResponse.builder().token(jwtService.getToken(user)).build();
    }

    public AuthResponse register(RegisterRequest request) {
        Usuario usuario = new Usuario();
        usuario.setNombreUsuario(request.getNombreUsuario());
        usuario.setNombre(request.getNombre());
        usuario.setApellidos(request.getApellidos());
        usuario.setFechaRegistro(LocalDateTime.now());
        usuario.setCorreo(request.getCorreo());
        usuario.setContrasena(passwordEncoder.encode(request.getContrasena()));
        usuario.setRol(request.getRol() != null ? request.getRol() : RolUsuario.BARBERO);
        usuarioService.save(usuario);
        return AuthResponse.builder().token(jwtService.getToken(usuario)).build();
    }
}

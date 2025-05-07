package com.sergiherrero.TaskPro.spring.services;

import com.sergiherrero.TaskPro.spring.auth.AuthResponse;
import com.sergiherrero.TaskPro.spring.auth.LoginRequest;
import com.sergiherrero.TaskPro.spring.auth.RegisterRequest;
import com.sergiherrero.TaskPro.spring.entities.Usuario;
import com.sergiherrero.TaskPro.spring.utils.PasswordUtils;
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
    authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));
    UserDetails user = usuarioService.findByUsername(loginRequest.getUsername()).orElseThrow(() -> new UsernameNotFoundException(loginRequest.getUsername()));
    String token = jwtService.getToken(user);
    return AuthResponse.builder().token(token).build();
  }
  public AuthResponse register(RegisterRequest registerRequest) {
    Usuario usuario = new Usuario();
    usuario.setNombreUsuario(registerRequest.getNombreUsuario());
    usuario.setNombre(registerRequest.getNombre());
    usuario.setApellidos(registerRequest.getApellidos());
    usuario.setFechaRegistro(LocalDateTime.now());
    usuario.setCorreo(registerRequest.getCorreo());
    usuario.setContrasena(passwordEncoder.encode(registerRequest.getContrasena()));
    usuario.setPerfilPublicoPrivado(registerRequest.isPerfilPublicoPrivado());
    usuarioService.save(usuario);
    return AuthResponse.builder().token(jwtService.getToken(usuario)).build();
  }
}

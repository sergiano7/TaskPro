package com.sergiherrero.TaskPro.spring.controllers;

import com.sergiherrero.TaskPro.spring.AuthRequestDTO;
import com.sergiherrero.TaskPro.spring.entities.Habito;
import com.sergiherrero.TaskPro.spring.entities.Usuario;
import com.sergiherrero.TaskPro.spring.services.JwtService;
import com.sergiherrero.TaskPro.spring.services.UsuarioServiceImpl;
import com.sergiherrero.TaskPro.spring.utils.PasswordUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UsuarioRestController {

  private final UsuarioServiceImpl usuarioService;

  @GetMapping("/username/{username}")
  public ResponseEntity<Usuario> getUserByUsername(@PathVariable String username){
    Usuario usuario =usuarioService.findByUsername(username).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    return ResponseEntity.ok(usuario);
  }
  @GetMapping("/id/{id}")
  public ResponseEntity<Usuario> getUsuarioById(@PathVariable Long id) {
    Usuario usuario = usuarioService.findById(id).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    return ResponseEntity.ok(usuario);
  }

  @GetMapping("/{id}/followers")
  public ResponseEntity<List<Usuario>> getFollowers(@PathVariable Long id) {
    List<Usuario> seguidores = usuarioService.findAllFollowers(id);
    return ResponseEntity.ok(seguidores);
  }

  @GetMapping("/{id}/followings")
  public ResponseEntity<List<Usuario>> getFollowings(@PathVariable Long id) {
    List<Usuario> seguidos = usuarioService.findAllFollowings(id);
    return ResponseEntity.ok(seguidos);
  }

  @PostMapping("/{id}/follow")
  public ResponseEntity<String> followUser(@PathVariable Long id, @RequestParam Long targetId) {
    usuarioService.follow(id, targetId);
    return ResponseEntity.ok("Has seguido al usuario con éxito.");
  }

  @DeleteMapping("/{id}/unfollow")
  public ResponseEntity<String> unfollowUser(@PathVariable Long id, @RequestParam Long targetId) {
    usuarioService.unfollow(id, targetId);
    return ResponseEntity.ok("Has dejado de seguir al usuario con éxito.");
  }

}

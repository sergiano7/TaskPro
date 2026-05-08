package com.sergiherrero.TaskPro.spring.controllers;

import com.sergiherrero.TaskPro.spring.entities.Usuario;
import com.sergiherrero.TaskPro.spring.services.UsuarioServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/barberos")
@RequiredArgsConstructor
public class UsuarioRestController {

    private final UsuarioServiceImpl usuarioService;

    @GetMapping
    public ResponseEntity<List<Usuario>> getAllBarberos() {
        return ResponseEntity.ok(usuarioService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> getBarberoById(@PathVariable Long id) {
        Usuario usuario = usuarioService.findById(id)
                .orElseThrow(() -> new RuntimeException("Barbero no encontrado"));
        return ResponseEntity.ok(usuario);
    }

    @GetMapping("/username/{username}")
    public ResponseEntity<Usuario> getBarberoByUsername(@PathVariable String username) {
        Usuario usuario = usuarioService.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Barbero no encontrado"));
        return ResponseEntity.ok(usuario);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBarbero(@PathVariable Long id) {
        usuarioService.findById(id)
                .orElseThrow(() -> new RuntimeException("Barbero no encontrado"));
        usuarioService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

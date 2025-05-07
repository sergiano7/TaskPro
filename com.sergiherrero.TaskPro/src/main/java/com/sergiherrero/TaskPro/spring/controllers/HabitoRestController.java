package com.sergiherrero.TaskPro.spring.controllers;

import com.sergiherrero.TaskPro.spring.entities.Habito;
import com.sergiherrero.TaskPro.spring.services.HabitoServiceImpl;
import com.sergiherrero.TaskPro.spring.services.UsuarioServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/habitos")
@RequiredArgsConstructor
public class HabitoRestController {

  private final HabitoServiceImpl habitoService;

  private final UsuarioServiceImpl usuarioService;

  @GetMapping("/user/{id}")
  public ResponseEntity<List<Habito>> getHabitosByUserId(@PathVariable Long id){
    List<Habito> habitos = habitoService.findByUserId(id);
    return ResponseEntity.ok(habitos);
  }

  @PostMapping("/user/{id}")
  public ResponseEntity<String> nuevoHabito(@RequestBody Habito habito, @PathVariable Long id) {
    var usuario = usuarioService.findById(id).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

    // Asociar el usuario al hábito
    habito.setUsuario(usuario);

    // Guardar el hábito en la base de datos
    habitoService.save(habito);

    return ResponseEntity.ok("Hábito creado correctamente.");
  }



}

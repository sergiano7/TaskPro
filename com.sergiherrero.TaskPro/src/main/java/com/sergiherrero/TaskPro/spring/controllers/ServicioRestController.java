package com.sergiherrero.TaskPro.spring.controllers;

import com.sergiherrero.TaskPro.spring.entities.Servicio;
import com.sergiherrero.TaskPro.spring.services.ServicioServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/servicios")
@RequiredArgsConstructor
public class ServicioRestController {

    private final ServicioServiceImpl servicioService;

    @GetMapping
    public ResponseEntity<List<Servicio>> getAllServicios() {
        return ResponseEntity.ok(servicioService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Servicio> getServicioById(@PathVariable Long id) {
        Servicio servicio = servicioService.findById(id)
                .orElseThrow(() -> new RuntimeException("Servicio no encontrado"));
        return ResponseEntity.ok(servicio);
    }

    @PostMapping
    public ResponseEntity<Servicio> createServicio(@RequestBody Servicio servicio) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicioService.save(servicio));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Servicio> updateServicio(@PathVariable Long id, @RequestBody Servicio servicioData) {
        Servicio servicio = servicioService.findById(id)
                .orElseThrow(() -> new RuntimeException("Servicio no encontrado"));
        servicio.setNombre(servicioData.getNombre());
        servicio.setDescripcion(servicioData.getDescripcion());
        servicio.setPrecio(servicioData.getPrecio());
        servicio.setDuracionMinutos(servicioData.getDuracionMinutos());
        return ResponseEntity.ok(servicioService.save(servicio));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteServicio(@PathVariable Long id) {
        servicioService.findById(id)
                .orElseThrow(() -> new RuntimeException("Servicio no encontrado"));
        servicioService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

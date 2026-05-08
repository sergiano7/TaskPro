package com.sergiherrero.TaskPro.spring.controllers;

import com.sergiherrero.TaskPro.spring.dto.CitaRequest;
import com.sergiherrero.TaskPro.spring.dto.EstadoRequest;
import com.sergiherrero.TaskPro.spring.entities.*;
import com.sergiherrero.TaskPro.spring.services.CitaServiceImpl;
import com.sergiherrero.TaskPro.spring.services.ClienteServiceImpl;
import com.sergiherrero.TaskPro.spring.services.ServicioServiceImpl;
import com.sergiherrero.TaskPro.spring.services.UsuarioServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/citas")
@RequiredArgsConstructor
public class CitaRestController {

    private final CitaServiceImpl citaService;
    private final ClienteServiceImpl clienteService;
    private final UsuarioServiceImpl usuarioService;
    private final ServicioServiceImpl servicioService;

    @GetMapping
    public ResponseEntity<List<Cita>> getAllCitas() {
        return ResponseEntity.ok(citaService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cita> getCitaById(@PathVariable Long id) {
        Cita cita = citaService.findById(id)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada"));
        return ResponseEntity.ok(cita);
    }

    @GetMapping("/fecha/{fecha}")
    public ResponseEntity<List<Cita>> getCitasByFecha(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        return ResponseEntity.ok(citaService.findByFecha(fecha));
    }

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<Cita>> getCitasByCliente(@PathVariable Long clienteId) {
        return ResponseEntity.ok(citaService.findByCliente(clienteId));
    }

    @GetMapping("/barbero/{barberoId}")
    public ResponseEntity<List<Cita>> getCitasByBarbero(@PathVariable Long barberoId) {
        return ResponseEntity.ok(citaService.findByBarbero(barberoId));
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<Cita>> getCitasByEstado(@PathVariable EstadoCita estado) {
        return ResponseEntity.ok(citaService.findByEstado(estado));
    }

    @PostMapping
    public ResponseEntity<Cita> createCita(@RequestBody CitaRequest request) {
        Cliente cliente = clienteService.findById(request.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        Usuario barbero = usuarioService.findById(request.getBarberoId())
                .orElseThrow(() -> new RuntimeException("Barbero no encontrado"));
        Servicio servicio = servicioService.findById(request.getServicioId())
                .orElseThrow(() -> new RuntimeException("Servicio no encontrado"));

        Cita cita = new Cita();
        cita.setCliente(cliente);
        cita.setBarbero(barbero);
        cita.setServicio(servicio);
        cita.setFechaHora(request.getFechaHora());
        cita.setNotas(request.getNotas());
        cita.setEstado(EstadoCita.PENDIENTE);

        return ResponseEntity.status(HttpStatus.CREATED).body(citaService.save(cita));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cita> updateCita(@PathVariable Long id, @RequestBody CitaRequest request) {
        Cita cita = citaService.findById(id)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada"));

        if (request.getClienteId() != null) {
            Cliente cliente = clienteService.findById(request.getClienteId())
                    .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
            cita.setCliente(cliente);
        }
        if (request.getBarberoId() != null) {
            Usuario barbero = usuarioService.findById(request.getBarberoId())
                    .orElseThrow(() -> new RuntimeException("Barbero no encontrado"));
            cita.setBarbero(barbero);
        }
        if (request.getServicioId() != null) {
            Servicio servicio = servicioService.findById(request.getServicioId())
                    .orElseThrow(() -> new RuntimeException("Servicio no encontrado"));
            cita.setServicio(servicio);
        }
        if (request.getFechaHora() != null) {
            cita.setFechaHora(request.getFechaHora());
        }
        if (request.getNotas() != null) {
            cita.setNotas(request.getNotas());
        }

        return ResponseEntity.ok(citaService.save(cita));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<Cita> updateEstado(@PathVariable Long id, @RequestBody EstadoRequest request) {
        Cita cita = citaService.findById(id)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada"));
        cita.setEstado(request.getEstado());
        return ResponseEntity.ok(citaService.save(cita));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCita(@PathVariable Long id) {
        citaService.findById(id)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada"));
        citaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

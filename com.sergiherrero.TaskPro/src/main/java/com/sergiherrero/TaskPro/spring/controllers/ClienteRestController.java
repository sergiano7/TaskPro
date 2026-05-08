package com.sergiherrero.TaskPro.spring.controllers;

import com.sergiherrero.TaskPro.spring.entities.Cliente;
import com.sergiherrero.TaskPro.spring.services.ClienteServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteRestController {

    private final ClienteServiceImpl clienteService;

    @GetMapping
    public ResponseEntity<List<Cliente>> getAllClientes() {
        return ResponseEntity.ok(clienteService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> getClienteById(@PathVariable Long id) {
        Cliente cliente = clienteService.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        return ResponseEntity.ok(cliente);
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Cliente>> buscarClientes(@RequestParam String q) {
        return ResponseEntity.ok(clienteService.buscar(q));
    }

    @GetMapping("/telefono/{telefono}")
    public ResponseEntity<List<Cliente>> getClientesByTelefono(@PathVariable String telefono) {
        return ResponseEntity.ok(clienteService.findByTelefono(telefono));
    }

    @PostMapping
    public ResponseEntity<Cliente> createCliente(@RequestBody Cliente cliente) {
        cliente.setFechaRegistro(LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.save(cliente));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cliente> updateCliente(@PathVariable Long id, @RequestBody Cliente clienteData) {
        Cliente cliente = clienteService.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        cliente.setNombre(clienteData.getNombre());
        cliente.setApellidos(clienteData.getApellidos());
        cliente.setTelefono(clienteData.getTelefono());
        cliente.setCorreo(clienteData.getCorreo());
        return ResponseEntity.ok(clienteService.save(cliente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCliente(@PathVariable Long id) {
        clienteService.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        clienteService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

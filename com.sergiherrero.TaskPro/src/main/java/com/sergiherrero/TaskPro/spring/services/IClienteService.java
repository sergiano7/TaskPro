package com.sergiherrero.TaskPro.spring.services;

import com.sergiherrero.TaskPro.spring.entities.Cliente;

import java.util.List;
import java.util.Optional;

public interface IClienteService {
    List<Cliente> findAll();
    Optional<Cliente> findById(Long id);
    Cliente save(Cliente cliente);
    void delete(Long id);
    List<Cliente> findByTelefono(String telefono);
    List<Cliente> buscar(String termino);
}

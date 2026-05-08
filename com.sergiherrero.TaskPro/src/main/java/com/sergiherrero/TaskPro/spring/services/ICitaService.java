package com.sergiherrero.TaskPro.spring.services;

import com.sergiherrero.TaskPro.spring.entities.Cita;
import com.sergiherrero.TaskPro.spring.entities.EstadoCita;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ICitaService {
    List<Cita> findAll();
    Optional<Cita> findById(Long id);
    Cita save(Cita cita);
    void delete(Long id);
    List<Cita> findByFecha(LocalDate fecha);
    List<Cita> findByCliente(Long clienteId);
    List<Cita> findByBarbero(Long barberoId);
    List<Cita> findByEstado(EstadoCita estado);
}

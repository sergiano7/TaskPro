package com.sergiherrero.TaskPro.spring.dao;

import com.sergiherrero.TaskPro.spring.entities.Cita;
import com.sergiherrero.TaskPro.spring.entities.EstadoCita;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public interface ICitaDAO extends CrudRepository<Cita, Long> {
    List<Cita> findByFechaHoraBetween(LocalDateTime inicio, LocalDateTime fin);
    List<Cita> findByClienteClienteID(Long clienteId);
    List<Cita> findByBarberoUsuarioID(Long barberoId);
    List<Cita> findByEstado(EstadoCita estado);
}

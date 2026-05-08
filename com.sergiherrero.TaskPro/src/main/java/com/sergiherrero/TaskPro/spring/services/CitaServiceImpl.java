package com.sergiherrero.TaskPro.spring.services;

import com.sergiherrero.TaskPro.spring.dao.ICitaDAO;
import com.sergiherrero.TaskPro.spring.entities.Cita;
import com.sergiherrero.TaskPro.spring.entities.EstadoCita;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CitaServiceImpl implements ICitaService {

    @Autowired
    private ICitaDAO citaDAO;

    @Override
    @Transactional(readOnly = true)
    public List<Cita> findAll() {
        return (List<Cita>) citaDAO.findAll();
    }

    @Override
    public Optional<Cita> findById(Long id) {
        return citaDAO.findById(id);
    }

    @Override
    public Cita save(Cita cita) {
        return citaDAO.save(cita);
    }

    @Override
    public void delete(Long id) {
        citaDAO.deleteById(id);
    }

    @Override
    public List<Cita> findByFecha(LocalDate fecha) {
        LocalDateTime inicio = fecha.atStartOfDay();
        LocalDateTime fin = fecha.atTime(23, 59, 59);
        return citaDAO.findByFechaHoraBetween(inicio, fin);
    }

    @Override
    public List<Cita> findByCliente(Long clienteId) {
        return citaDAO.findByClienteClienteID(clienteId);
    }

    @Override
    public List<Cita> findByBarbero(Long barberoId) {
        return citaDAO.findByBarberoUsuarioID(barberoId);
    }

    @Override
    public List<Cita> findByEstado(EstadoCita estado) {
        return citaDAO.findByEstado(estado);
    }
}

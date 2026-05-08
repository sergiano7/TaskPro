package com.sergiherrero.TaskPro.spring.services;

import com.sergiherrero.TaskPro.spring.entities.Servicio;

import java.util.List;
import java.util.Optional;

public interface IServicioService {
    List<Servicio> findAll();
    Optional<Servicio> findById(Long id);
    Servicio save(Servicio servicio);
    void delete(Long id);
}

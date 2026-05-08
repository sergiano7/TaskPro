package com.sergiherrero.TaskPro.spring.dao;

import com.sergiherrero.TaskPro.spring.entities.Servicio;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Component;

@Component
public interface IServicioDAO extends CrudRepository<Servicio, Long> {
}

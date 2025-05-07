package com.sergiherrero.TaskPro.spring.services;

import com.sergiherrero.TaskPro.spring.entities.Tarea;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface ITareaService {
  public List<Tarea> findAll();
  public Optional<Tarea> findById(Long id);
  public void save(Tarea tarea);
  public void delete(Tarea tarea);
}

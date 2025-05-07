package com.sergiherrero.TaskPro.spring.services;

import com.sergiherrero.TaskPro.spring.entities.Habito;
import com.sergiherrero.TaskPro.spring.entities.Tarea;
import com.sergiherrero.TaskPro.spring.entities.Usuario;

import java.util.List;
import java.util.Optional;

public interface IHabitoService {
  public List<Habito> findAll();
  public Optional<Habito> findById(Long id);
  public void save(Habito habito);
  public void delete(Habito habito);
  public void edit(Habito habito);
  public List<Habito> findByUserId(Long id);
}

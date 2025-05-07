package com.sergiherrero.TaskPro.spring.services;

import com.sergiherrero.TaskPro.spring.dao.ITareaDAO;
import com.sergiherrero.TaskPro.spring.entities.Tarea;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class TareaServiceImpl implements ITareaService {

  @Autowired
  private ITareaDAO tareaDAO;
  @Override
  @Transactional (readOnly = true)
  public List<Tarea> findAll() {
    return (List<Tarea>)tareaDAO.findAll();
  }
  @Override
  public Optional<Tarea> findById(Long id) {
    return tareaDAO.findById(id);
  }

  @Override
  public void save(Tarea tarea) {
    tareaDAO.save(tarea);
  }

  @Override
  public void delete(Tarea tarea) {
    tareaDAO.delete(tarea);
  }
}

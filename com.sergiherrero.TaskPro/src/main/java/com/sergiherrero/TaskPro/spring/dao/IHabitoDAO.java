package com.sergiherrero.TaskPro.spring.dao;

import com.sergiherrero.TaskPro.spring.entities.Habito;
import com.sergiherrero.TaskPro.spring.entities.Usuario;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface IHabitoDAO extends CrudRepository<Habito, Long> {
  List<Habito> findByUsuario(Usuario usuario);
}

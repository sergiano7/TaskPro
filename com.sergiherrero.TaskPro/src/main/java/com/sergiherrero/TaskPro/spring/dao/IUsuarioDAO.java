package com.sergiherrero.TaskPro.spring.dao;

import org.springframework.data.repository.CrudRepository;
import com.sergiherrero.TaskPro.spring.entities.Usuario;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public interface IUsuarioDAO extends CrudRepository<Usuario, Long> {
  Usuario findUsuariosByNombreUsuario(String username);
}

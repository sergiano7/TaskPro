package com.sergiherrero.TaskPro.spring.services;

import com.sergiherrero.TaskPro.spring.entities.Usuario;

import java.util.List;
import java.util.Optional;

public interface IUsuarioService {
    List<Usuario> findAll();
    Optional<Usuario> findById(Long id);
    Usuario save(Usuario usuario);
    void delete(Long id);
    Optional<Usuario> findByUsername(String username);
}

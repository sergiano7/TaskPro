package com.sergiherrero.TaskPro.spring.services;

import com.sergiherrero.TaskPro.spring.dao.IUsuarioDAO;
import com.sergiherrero.TaskPro.spring.entities.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServiceImpl implements IUsuarioService {

    public UsuarioServiceImpl() {}

    @Autowired
    private IUsuarioDAO usuarioDAO;

    @Override
    @Transactional(readOnly = true)
    public List<Usuario> findAll() {
        return (List<Usuario>) usuarioDAO.findAll();
    }

    @Override
    public Optional<Usuario> findById(Long id) {
        return usuarioDAO.findById(id);
    }

    @Override
    public Usuario save(Usuario usuario) {
        return usuarioDAO.save(usuario);
    }

    @Override
    public void delete(Long id) {
        usuarioDAO.deleteById(id);
    }

    @Override
    public Optional<Usuario> findByUsername(String username) {
        return Optional.ofNullable(usuarioDAO.findUsuariosByNombreUsuario(username));
    }
}

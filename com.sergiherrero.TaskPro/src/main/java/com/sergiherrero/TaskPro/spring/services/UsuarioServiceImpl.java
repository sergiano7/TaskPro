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
  public void delete(Usuario usuario) {
    usuarioDAO.delete(usuario);
  }

  @Override
  public Optional<Usuario> login(String username, String password) {
    //TODO
    return Optional.empty();
  }

  @Override
  public Optional<Usuario> findByUsername(String username) {
    return Optional.ofNullable(usuarioDAO.findUsuariosByNombreUsuario(username));
  }

  @Transactional
  @Override
  public List<Usuario> findAllFollowings(Long id) {
    Usuario usuario = usuarioDAO.findById(id).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    return usuario.getSeguidos().stream().toList();
  }

  @Transactional
  @Override
  public List<Usuario> findAllFollowers(Long id) {
    Usuario usuario = usuarioDAO.findById(id).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    return usuario.getSeguidores().stream().toList();
  }
  @Transactional
  @Override
  public void follow(Long userId, Long targetId) {
    Usuario user = usuarioDAO.findById(userId).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    Usuario target = usuarioDAO.findById(targetId).orElseThrow(() -> new RuntimeException("Usuario objetivo no encontrado"));

    target.getSeguidores().add(user);
    usuarioDAO.save(target);
  }

  @Transactional
  @Override
  public void unfollow(Long userId, Long targetId) {
    Usuario user = usuarioDAO.findById(userId).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    Usuario target = usuarioDAO.findById(targetId).orElseThrow(() -> new RuntimeException("Usuario objetivo no encontrado"));

    target.getSeguidores().remove(user);
    usuarioDAO.save(target);
  }

}

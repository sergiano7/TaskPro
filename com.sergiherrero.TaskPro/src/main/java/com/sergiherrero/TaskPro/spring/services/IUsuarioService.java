package com.sergiherrero.TaskPro.spring.services;

import com.sergiherrero.TaskPro.spring.entities.Usuario;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

public interface IUsuarioService {
  public List<Usuario> findAll();
  public Optional<Usuario> findById(Long id);
  public Usuario save(Usuario usuario);
  public void delete(Usuario usuario);
  public Optional<Usuario> login(String username,String password);
  public Optional<Usuario> findByUsername(String username);

  @Transactional
  List<Usuario> findAllFollowings(Long id);

  @Transactional
  List<Usuario> findAllFollowers(Long id);

  @Transactional
  void follow(Long userId, Long targetId);

  @Transactional
  void unfollow(Long userId, Long targetId);
}

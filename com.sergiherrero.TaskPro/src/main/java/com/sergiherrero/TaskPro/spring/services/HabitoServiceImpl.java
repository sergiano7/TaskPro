package com.sergiherrero.TaskPro.spring.services;

import com.sergiherrero.TaskPro.spring.dao.IHabitoDAO;
import com.sergiherrero.TaskPro.spring.dao.IUsuarioDAO;
import com.sergiherrero.TaskPro.spring.entities.Habito;
import com.sergiherrero.TaskPro.spring.entities.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class HabitoServiceImpl implements IHabitoService {
  @Autowired
  private IHabitoDAO habitoDAO;
  @Autowired
  private IUsuarioDAO usuarioDAO;
  @Override
  public List<Habito> findAll() {
    return (List<Habito>) habitoDAO.findAll();
  }

  @Override
  public Optional<Habito> findById(Long id) {
    return Optional.empty();
  }

  @Override
  public void save(Habito habito) {
    habitoDAO.save(habito);
  }

  @Override
  public void delete(Habito habito) {
    habitoDAO.delete(habito);
  }

  @Override
  public void edit(Habito habito) {
    habitoDAO.save(habito);
  }

  @Override
  public List<Habito> findByUserId(Long id) {
    return habitoDAO.findByUsuario(usuarioDAO.findById(id).orElseThrow(()-> new UsernameNotFoundException("Usuario no encontrado")));
  }
}

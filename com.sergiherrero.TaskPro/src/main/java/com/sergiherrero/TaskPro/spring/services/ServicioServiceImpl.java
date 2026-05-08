package com.sergiherrero.TaskPro.spring.services;

import com.sergiherrero.TaskPro.spring.dao.IServicioDAO;
import com.sergiherrero.TaskPro.spring.entities.Servicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ServicioServiceImpl implements IServicioService {

    @Autowired
    private IServicioDAO servicioDAO;

    @Override
    @Transactional(readOnly = true)
    public List<Servicio> findAll() {
        return (List<Servicio>) servicioDAO.findAll();
    }

    @Override
    public Optional<Servicio> findById(Long id) {
        return servicioDAO.findById(id);
    }

    @Override
    public Servicio save(Servicio servicio) {
        return servicioDAO.save(servicio);
    }

    @Override
    public void delete(Long id) {
        servicioDAO.deleteById(id);
    }
}

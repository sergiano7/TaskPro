package com.sergiherrero.TaskPro.spring.services;

import com.sergiherrero.TaskPro.spring.dao.IClienteDAO;
import com.sergiherrero.TaskPro.spring.entities.Cliente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteServiceImpl implements IClienteService {

    @Autowired
    private IClienteDAO clienteDAO;

    @Override
    @Transactional(readOnly = true)
    public List<Cliente> findAll() {
        return (List<Cliente>) clienteDAO.findAll();
    }

    @Override
    public Optional<Cliente> findById(Long id) {
        return clienteDAO.findById(id);
    }

    @Override
    public Cliente save(Cliente cliente) {
        return clienteDAO.save(cliente);
    }

    @Override
    public void delete(Long id) {
        clienteDAO.deleteById(id);
    }

    @Override
    public List<Cliente> findByTelefono(String telefono) {
        return clienteDAO.findByTelefono(telefono);
    }

    @Override
    public List<Cliente> buscar(String termino) {
        return clienteDAO.findByNombreContainingIgnoreCaseOrApellidosContainingIgnoreCase(termino, termino);
    }
}

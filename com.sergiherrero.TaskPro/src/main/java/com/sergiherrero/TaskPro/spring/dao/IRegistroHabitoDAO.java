package com.sergiherrero.TaskPro.spring.dao;

import com.sergiherrero.TaskPro.spring.entities.RegistroHabito;
import org.springframework.data.repository.CrudRepository;

public interface IRegistroHabitoDAO extends CrudRepository<RegistroHabito, Long> {
}

package com.sergiherrero.TaskPro.spring.dao;

import com.sergiherrero.TaskPro.spring.entities.Tarea;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Component;

@Component
public interface ITareaDAO extends CrudRepository<Tarea, Long> {

}

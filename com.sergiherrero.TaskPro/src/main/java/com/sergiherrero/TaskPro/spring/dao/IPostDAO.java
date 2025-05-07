package com.sergiherrero.TaskPro.spring.dao;

import com.sergiherrero.TaskPro.spring.entities.Post;
import org.springframework.data.repository.CrudRepository;

public interface IPostDAO extends CrudRepository<Post, Long> {
}

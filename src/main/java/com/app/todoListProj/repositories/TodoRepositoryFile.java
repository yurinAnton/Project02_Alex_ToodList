package com.app.todoListProj.repositories;

import java.util.List;

import org.springframework.data.domain.Example;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.app.todoListProj.model.TodoItem;


@Repository
public interface TodoRepositoryFile extends JpaRepository<TodoItem, Long>{

	
}

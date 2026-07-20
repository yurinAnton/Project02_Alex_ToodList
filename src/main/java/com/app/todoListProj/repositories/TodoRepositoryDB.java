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
public interface TodoRepositoryDB extends JpaRepository<TodoItem, Long>{

//	@Query("SELECT * FROM TodoBD WHERE title LIKE :serarchTerm")
//	List<TodoItem> findByTitle(@Param("title") String serarchTerm);
//
//	@Query("SELECT * FROM TodoBD")
//	List<TodoItem> findAll();
//	
//	@Query("INSERT INTO TodoBD (title, description) VALUES (titleTerm, descTerm)")
//	TodoItem create(@Param("title") String titleTerm, @Param("description") String descTerm);
	
}

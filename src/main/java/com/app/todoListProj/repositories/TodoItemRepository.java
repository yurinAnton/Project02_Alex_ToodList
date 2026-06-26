package com.app.todoListProj.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.app.todoListProj.model.TodoItem;


@Repository
public interface TodoItemRepository extends JpaRepository<TodoItem, Long>{

}

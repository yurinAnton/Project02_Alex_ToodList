package com.app.todoListProj.services;


import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.app.todoListProj.model.TodoItem;
import com.app.todoListProj.repositories.TodoRepositoryFile;

@Service
public class ServiceDB {
	
//	private final TodoItemRepository repository;
//	
//    public ServiceDB(TodoItemRepository repository) {
//		this.repository = repository;
//	}
//
//    public List<TodoItem> getTodosFromDB() {
//        List<TodoItem> list = new ArrayList<>();
//        
//        list.addAll(repository.findAll());
//        return list;
//    }
//    
//    public TodoItem createTodoDB(TodoItem todo) {
//
//    	return todo;
//    }

//    public void delete(Long id) {
//        List<TodoItem> todos = getAllTodos();
//        todos.removeIf(t -> t.getId().equals(id));
//        rewriteFile(todos);
//    }
//
//    public void deleteAll() {
//        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
//            List<TodoItem> emptyList = new ArrayList<>();
//            rewriteFile(emptyList);
//            counter.set(1);
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    public TodoItem searchAllItems(String searchTitle) {
//        List<TodoItem> todos = getAllTodos();
//        TodoItem finded = null;
//        for (TodoItem t : todos) {
//            if (t.getTitle().contains(searchTitle)) {
//                finded = t;
//            }
//        }
//        return finded;
//    }
//
//    public TodoItem update(Long id, TodoItem updated) {
//        List<TodoItem> todos = getAllTodos();
//        for (TodoItem t : todos) {
//            if (t.getId().equals(id)) {
//                t.setDescription(updated.getDescription());
//            }
//        }
//        rewriteFile(todos);
//        return updated;
//    }
//
//
//    private void rewriteFile(List<TodoItem> todos) {
//        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
//            for (TodoItem t : todos) {
//                bw.write(t.getId() + "," + t.getTitle() + "," + t.getDescription());
//                bw.newLine();
//            }
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }

    
}

package com.app.todoListProj.controllers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.app.todoListProj.services.TodoService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.app.todoListProj.model.TodoItem;
import com.app.todoListProj.repositories.TodoItemRepository;


@Controller
public class TodoController {
	

	private final TodoService todoService;
	
	public TodoController( TodoService todoService) {
        this.todoService = todoService;
    }

	@GetMapping
	public String getIndex(Model model) {
		List<TodoItem> allTodos = todoService.getAllTodos();
		model.addAttribute("allTodos", allTodos);
		model.addAttribute("newTodo", new TodoItem());
		
		return "index";
	}
	
	@PostMapping("/add")
	public String add(@ModelAttribute TodoItem todoItem) {
		if(todoItem.getDescription().isEmpty() && todoItem.getTitle().isEmpty()) {
			return "index";
		}
		todoService.create(todoItem);
		return "redirect:/";
	}
	
	@PostMapping("/delete/{id}")
	public String deleteItem(@PathVariable("id") Long id) {
		todoService.delete(id);
		return "redirect:/";
	}
	
	@PostMapping("/removeAll")
	public String removeAllItems() {
		todoService.deleteAll();
		return "redirect:/";
	}
	
	@PostMapping("/search")
	public String searchItem(@RequestParam("searchTerm") String searchTerm, Model model) {
		List<TodoItem> allTodos = List.of(todoService.findItem(searchTerm));
		List<TodoItem> searchResults = new ArrayList<>();
		
		for(TodoItem item:allTodos){
			if(item.getTitle().toLowerCase().contains(searchTerm)) {
				searchResults.add(item);
			}
		}
		model.addAttribute("allTodos", searchResults);
		model.addAttribute("newTodo", new TodoItem());
		model.addAttribute("searchTerm", searchTerm);
		
		return "index";
	}
	

//	@Override
//	public void run(String... args) throws Exception {
//		todoRepository.save(new TodoItem("Task1", "Description making coffe1"));
//		todoRepository.save(new TodoItem("Task2", "Description making coffe2"));
//	}

}

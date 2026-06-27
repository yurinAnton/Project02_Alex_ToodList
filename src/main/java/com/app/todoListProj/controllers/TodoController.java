package com.app.todoListProj.controllers;

import java.util.ArrayList;
import java.util.List;

import com.app.todoListProj.services.TodoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.app.todoListProj.model.TodoItem;


@Controller
@RequestMapping("/")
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
		List<TodoItem> allTodos = List.of(todoService.searchAllItems(searchTerm));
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

	@GetMapping("/edit/{id}")
	public String edit(@PathVariable Long id, Model model) {
		TodoItem todo = todoService.getAllTodos()
				.stream()
				.filter(t -> t.getId().equals(id))
				.findFirst()
				.orElse(null);
		model.addAttribute("todo", todo);
		return "edit";
	}

	@PostMapping("/update/{id}")
	public String updateItem(@PathVariable Long id,
							 @RequestParam String title,
							 @RequestParam("updateDescription") String updateDescription
							 ) {
		TodoItem updated = new TodoItem(id, title, updateDescription);
		todoService.update(id, updated);
		return "redirect:/";
	}

//	@PostMapping("/update/{id}")
//	public String updateItem(@PathVariable Long id,
//							 @RequestParam String title,
//							 @RequestParam("updateDescription") String updateDescription
//	) {
//		TodoItem updated = new TodoItem(id, title, updateDescription);
//		todoService.update(id, updated);
//		return "redirect:/";
//	}


}

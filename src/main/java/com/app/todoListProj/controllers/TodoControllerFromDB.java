package com.app.todoListProj.controllers;
	

import java.util.ArrayList;
import java.util.List;
import com.app.todoListProj.services.ServiceDB;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.app.todoListProj.model.TodoItem;
import com.app.todoListProj.repositories.TodoRepositoryFile;



@Controller
@RequestMapping("/db")
public class TodoControllerFromDB {
		
	private final ServiceDB serviceDB;
	
	public TodoControllerFromDB(ServiceDB serviceDB) {
		this.serviceDB = serviceDB;
	}

	
	@GetMapping("/getTodosDB")
	public String getAllFromDB(Model model) {
//		List<TodoItem> todos = serviceDB.getTodosFromDB();
//		model.addAttribute("todosFromDB", todos);
//		model.addAttribute("newTodo", new TodoItem());
		return "indexDb";
	}


//		@PostMapping("/add")
//		public String add(@ModelAttribute TodoItem todoItem) {
//			if(todoItem.getDescription().isEmpty() && todoItem.getTitle().isEmpty()) {
//				return "indexFl";
//			}
//			todoService.create(todoItem);
//			return "redirect:/";
//		}
//		
//		@PostMapping("/delete/{id}")
//		public String deleteItem(@PathVariable("id") Long id) {
//			todoService.delete(id);
//			return "redirect:/";
//		}
//		
//		@PostMapping("/removeAll")
//		public String removeAllItems() {
//			todoService.deleteAll();
//			return "redirect:/";
//		}
//		
//		@PostMapping("/search")
//		public String searchItem(@RequestParam("searchTerm") String searchTerm, Model model) {
//			List<TodoItem> allTodos = List.of(todoService.searchAllItems(searchTerm));
//			List<TodoItem> searchResults = new ArrayList<>();
//			
//			for(TodoItem item:allTodos){
//				if(item.getTitle().toLowerCase().contains(searchTerm)) {
//					searchResults.add(item);
//				}
//			}
//			model.addAttribute("allTodos", searchResults);
//			model.addAttribute("newTodo", new TodoItem());
//			model.addAttribute("searchTerm", searchTerm);
//			
//			return "index";
//		}
//
//		@GetMapping("/edit/{id}")
//		public String edit(@PathVariable Long id, Model model) {
//			TodoItem todo = todoService.getAllTodos()
//					.stream()
//					.filter(t -> t.getId().equals(id))
//					.findFirst()
//					.orElse(null);
//			model.addAttribute("todo", todo);
//			return "edit";
//		}
//
//		@PostMapping("/update/{id}")
//		public String update(@PathVariable Long id,
//								 @RequestParam("title") String title,
//								 @RequestParam("updateDescription") String updateDescription
//								 ) {
//			TodoItem updated = new TodoItem(id, title, updateDescription);
//			todoService.update(id, updated);
//			return "redirect:/";
//		}


}


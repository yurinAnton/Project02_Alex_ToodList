package com.app.todoListProj.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.UniqueConstraint;


@Entity
public class TodoItem {

	@Id
	@GeneratedValue
	private Long id;
	private String title;
	private String description;
	

	public TodoItem() {}

	public TodoItem(Long id, String title, String description) {
		this.id = id;
		this.title = title;
		this.description = description;
	}
	
	public TodoItem(String title, String description) {
		this.title = title;
		this.description = description;
	}

	public Long getId() {
		return id;
	}
	public void setId(Long id) {this.id = id;}
	
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public String toString() {
		return "TodoItem [id=" + id + ", title=" + title + ", description=" + description + "]";
	}
	
	
}

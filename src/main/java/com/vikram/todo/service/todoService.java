package com.vikram.todo.service;

import com.vikram.todo.model.todoItem;
import com.vikram.todo.repository.todoRepo;
import java.util.List;

public class todoService {
	//service layer needs a reference
	private final todoRepo repository;
	
	//connects this layer with the repository layer
	public todoService(todoRepo repository) {
		this.repository = repository;
	}
	
	//task validation and add
	public String addTask(String title){
		if(title == null || title.trim().isEmpty()) {
			return "Error: Task description cannot be empty !";
		}
		repository.save(title.trim());
		return "Task added successfully !";
	}
	
	//fetching all tasks safely
	public List<todoItem> getAllTasks(){
		return repository.findAll();
	}
	
	//completing a task
	public String completeTask(int id) {
		todoItem item = repository.findById(id);
		if(item == null) {
			return "Error: Task #"+ id +" not found !";
		}
		item.setStatus(true);
		return "Task #"+ id +" marked as completed !";
	}
	
	//validating and deleting task
	public String deleteTask(int id) {
		boolean isDeleted = repository.deleteById(id);
		if(isDeleted) {
			return "Task #" + id +" was deleted successfully !";
		}
		else {
			return "Error: Task#" + id + "unable to delete the task ! task does not exist !";
		}
	}
}
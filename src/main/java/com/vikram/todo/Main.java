package com.vikram.todo;

import com.vikram.todo.repository.todoRepo;
import com.vikram.todo.service.todoService;
import com.vikram.todo.ui.consoleMenu;

public class Main {

	public static void main(String[] args) {
		//store manager initialization
		todoRepo repository = new todoRepo();
		
		
		//pass repo to rule validation
		todoService service = new todoService(repository);
		
		//pass service to ui
		consoleMenu menu = new consoleMenu (service);
		
		//start app
		menu.start();	
	}

}
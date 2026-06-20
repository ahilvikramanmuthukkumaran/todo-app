package com.vikram.todo.ui;

import com.vikram.todo.model.todoItem;
import com.vikram.todo.repository.todoRepo;
import com.vikram.todo.service.todoService;
import java.util.List;
import java.util.Scanner;

public class consoleMenu {
	private final todoService todoService;
	private final Scanner scanner;
	
	//constructor for handling the user request
	public consoleMenu(todoService todoService){
		this.todoService = todoService;
		this.scanner = new Scanner(System.in);	
	}
	
	
	//options method for user input
	public void start() {
		boolean run = true;
		
		while(run) {
			System.out.println("\n-------DO IT NOW OR LATER-------");
			System.out.println("1.View Tasks:");
			System.out.println("2.Add a task:");
			System.out.println("3.Complete a task:");
			System.out.println("4.Delete a task:");
			System.out.println("5.Exit the app:");
			System.out.println("Enter the choice here:");
			
			int choice = scanner.nextInt();
			scanner.nextLine(); //consume the new line leftover character
			
			switch(choice) {
				case 1:
					displayTasks();
					break;
					
				case 2:
					System.out.print("Enter task description: ");
					String title = scanner.nextLine();
					String resultMessage = todoService.addTask(title);
					System.out.println(resultMessage);
					break;
					
				case 3:
					System.out.print("Enter Task ID to mark completed:");
					int completeId = scanner.nextInt();
					System.out.println(todoService.completeTask(completeId));
					break;
					
				case 4:
					System.out.print("Enter Task ID to Delete:");
					int deleteId = scanner.nextInt();
					System.out.println(todoService.deleteTask(deleteId));
					break;
					
				case 5:
					run = false;
					System.out.println("Exiting application !");
					break;
					
				default:
					System.out.println("Invalid choice enter a proper choice !");
			}
		}
		scanner.close();
	}
	
	//display tasks
	private void displayTasks() {
		List<todoItem> tasks = todoService.getAllTasks();
		if(tasks.isEmpty()) {
			System.out.println("Your todo list is empty !");
		}
		else {
			for(todoItem item : tasks) {
				System.out.println(item);//triggering toString() automatically
			}
		}
	}
}



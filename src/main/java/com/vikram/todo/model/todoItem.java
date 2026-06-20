package com.vikram.todo.model;

public class todoItem {
	//variable declarations
	private int id;
	private String title;
	private boolean status;
	
	//initializing constructor
	public todoItem(int id,String title) {
		this.id = id;
		this.title = title;
		this.status = false; //by default tasks should be false
	}
	
	//getters and setters for convenient data transport
	
	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public String getTitle() {
		return title;
	}
	
	public void setTitle(String title) {
		this.title = title;
	}
	
	public boolean getStatus() {
		return status;
	}
	
	public void setStatus(boolean status) {
		this.status = status;
	}
	
	//overriding the tostring()
	public String toString(){
		String stat = status ?  "[ X ]" :  "[   ]";
		return id + ". " + stat + " " + title;
	}
}

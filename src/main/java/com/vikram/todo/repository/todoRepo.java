package com.vikram.todo.repository;

import com.vikram.todo.model.todoItem;
import java.util.ArrayList;
import java.util.List;

public class todoRepo{
    // This ArrayList acts as our temporary in-memory database
    private final List<todoItem> todoList = new ArrayList<>();
    private int idCounter = 1; // Automatically assigns a unique ID to every new task

    //adding a new task
    public void save(String title) {
        todoItem newItem = new todoItem(idCounter++, title);
        todoList.add(newItem);
    }

    //fetching all tasks
    public List<todoItem> findAll() {
        return todoList;
    }

    //Find a single task by its ID
    public todoItem findById(int id) {
        for (todoItem item : todoList) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null; // Returns null if the ID doesn't exist
    }

    // 4. Delete a task by its ID
    public boolean deleteById(int id) {
        todoItem item = findById(id);
        if (item != null) {
            todoList.remove(item);
            return true; // task deletion successful
        }
        return false; // Task not found
    }
}
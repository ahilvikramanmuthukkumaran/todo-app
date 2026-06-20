# DO it now or Later 
# a todo application

A clean, modular, command-line To-Do application built using Java 21 and managed with Maven. This project implements a decoupled 3-tier architecture (UI ➔ Service ➔ Repository) ensuring a clean separation of concerns and data validation rules.

---

## 🚀 Features

* **View Tasks:** Displays an interactive, formatted checklist showing custom status checkboxes `[ ]` or `[X]`.
* **Add Tasks:** Safely trim and add new tasks with auto-incremented unique IDs.
* **Complete Tasks:** Update an active task's status to completed via its specific ID.
* **Delete Tasks:** Remove individual entries gracefully with automated bounds checking.
* **Robust Error Handling:** Built-in defenses against empty input strings and invalid task IDs to prevent runtime crashes.

---

## 🏗️ Architecture Design

The project is structured into distinct layers to separate business execution from memory management:

* **`com.vikram.todo` (Main):** The application core wrapper that wires and initializes the stack components.
* **`com.vikram.todo.model`:** The encapsulated blueprint defining the attributes of a single `TodoItem`.
* **`com.vikram.todo.repository`:** The data engine mimicking an in-memory database using a typed `ArrayList`.
* **`com.vikram.todo.service`:** The processing brain executing data validation rules and structural verification.
* **`com.vikram.todo.ui`:** An infinite terminal-loop console utility to parse and process user input safely.

---

## 🛠️ Tech Stack & Requirements

* **Language:** Java 21 (JavaSE-21)
* **Build Tool:** Maven 4.0+
* **IDE Support:** Eclipse / IntelliJ IDEA / VS Code

---

## 🏃 How to Run the Project

### Method 1: Using an IDE (Eclipse)
1. Import the project as an **Existing Maven Project**.
2. Navigate to `src/main/java/com/vikram/todo/Main.java`.
3. Right-click `Main.java` ➔ **Run As** ➔ **Java Application**.

### Method 2: Using the Command Line
Navigate to the project root directory (where `pom.xml` resides) and run:
```bash
mvn clean compile exec:java -Dexec.mainClass="com.vikram.todo.Main"

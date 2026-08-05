package controller;
//--- Controller ---
//TaskController.java
import java.util.ArrayList;
import java.util.List;
import Model.Task;
import views.TaskView;
public class TaskController {
 private List<Task> model; // The Model is represented by a list of Task objects
 private TaskView view;

 public TaskController(TaskView view) {
     this.model = new ArrayList<>();
     this.view = view;
 }

 public void handleUserInput() {
     int choice;
     do {
         view.displayMenu();
         choice = view.getUserChoice();

         switch (choice) {
             case 1:
                 createNewTask();
                 break;
             case 2:
                 viewTasks();
                 break;
             case 3:
                 updateTask();
                 break;
             case 4:
                 markTaskComplete();
                 break;
             case 5:
                 view.displayMessage("Exiting Task Manager. Goodbye!");
                 break;
             default:
                 view.displayError("Invalid choice. Please try again.");
         }
     } while (choice != 5);
 }

 private void createNewTask() {
     String title = view.getTaskTitle();
     String description = view.getTaskDescription();
     int priority = view.getTaskPriority();
     // For simplicity, dueDate is not requested in console for now, but could be added
     Task newTask = new Task(title, description, priority);
     model.add(newTask);
     view.displayMessage("Task created successfully!");
 }

 private void viewTasks() {
     view.displayTasks(model);
 }

 private void updateTask() {
     if (model.isEmpty()) {
         view.displayError("No tasks to update.");
         return;
     }
     viewTasks(); // Show tasks with indices
     try {
         int index = view.getTaskIndexToUpdate();
         if (index >= 0 && index < model.size()) {
             Task taskToUpdate = model.get(index);
             view.displayMessage("Updating Task: " + taskToUpdate.getTitle());
             taskToUpdate.setTitle(view.getTaskTitle());
             taskToUpdate.setDescription(view.getTaskDescription());
             taskToUpdate.setPriority(view.getTaskPriority());
             view.displayMessage("Task updated successfully!");
         } else {
             view.displayError("Invalid task index.");
         }
     } catch (NumberFormatException e) {
         view.displayError("Invalid input for task index. Please enter a number.");
     }
 }

 private void markTaskComplete() {
     if (model.isEmpty()) {
         view.displayError("No tasks to mark complete.");
         return;
     }
     viewTasks(); // Show tasks with indices
     try {
         int index = view.getTaskIndexToUpdate();
         if (index >= 0 && index < model.size()) {
             Task taskToComplete = model.get(index);
             taskToComplete.setCompleted(true);
             view.displayMessage("Task '" + taskToComplete.getTitle() + "' marked as complete!");
         } else {
             view.displayError("Invalid task index.");
         }
     } catch (NumberFormatException e) {
         view.displayError("Invalid input for task index. Please enter a number.");
     }
 }
}

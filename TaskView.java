package views;

//TaskView.java (View - Handles console output and input)
//--- View ---
//TaskView.java
import java.util.List;
import java.util.Scanner;
import Model.Task;
import views.TaskView;
public class TaskView {
 private Scanner scanner;

 public TaskView() {
     scanner = new Scanner(System.in);
 }

 public void displayMenu() {
     System.out.println("\n--- Task Manager Menu ---");
     System.out.println("1. Create New Task");
     System.out.println("2. View Task List");
     System.out.println("3. Update Task Details");
     System.out.println("4. Mark Task as Complete");
     System.out.println("5. Exit");
     System.out.print("Enter your choice: ");
 }

 public String getTaskTitle() {
     System.out.print("Enter task title: ");
     return scanner.nextLine();
 }

 public String getTaskDescription() {
     System.out.print("Enter task description: ");
     return scanner.nextLine();
 }

 public int getTaskPriority() {
     int priority = -1;
     while (priority < 1 || priority > 5) {
         System.out.print("Enter task priority (1-5, 1=High, 5=Low): ");
         try {
             priority = Integer.parseInt(scanner.nextLine());
         } catch (NumberFormatException e) {
             System.out.println("Invalid input. Please enter a number.");
         }
     }
     return priority;
 }

 public int getTaskIndexToUpdate() {
     System.out.print("Enter the index of the task to update/complete: ");
     return Integer.parseInt(scanner.nextLine()) - 1; // Adjust for 0-based index
 }

 public void displayTasks(List<Task> tasks) {
     if (tasks.isEmpty()) {
         System.out.println("No tasks found.");
         return;
     }
     System.out.println("\n--- Your Tasks ---");
     for (int i = 0; i < tasks.size(); i++) {
         System.out.println((i + 1) + ". " + tasks.get(i).toString());
     }
 }

 public void displayMessage(String message) {
     System.out.println(message);
 }

 public void displayError(String error) {
     System.err.println("Error: " + error);
 }

 public int getUserChoice() {
     int choice = -1;
     try {
         choice = Integer.parseInt(scanner.nextLine());
     } catch (NumberFormatException e) {
         // Handled by the controller
     }
     return choice;
 }
}



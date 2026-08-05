package Model;
import java.time.LocalDate;
	public class Task {
	    private String title;
	    private String description;
	    private int priority; // 1 (High) - 5 (Low)
	    private boolean completed;
	    private LocalDate dueDate;   
	    public Task(String title, String description, int priority) {
	        this.title = title;
	        this.description = description;
	        this.priority = priority;
	        this.completed = false; // Default to not completed
	    }

	    public Task(String title, String description, int priority, LocalDate dueDate) {
	        this(title, description, priority);
	        this.dueDate = dueDate;
	    }

	    // Getters
	    public String getTitle() { return title; }
	    public String getDescription() { return description; }
	    public int getPriority() { return priority; }
	    public boolean isCompleted() { return completed; }
	    public LocalDate getDueDate() { return dueDate; }

	    // Setters
	    public void setTitle(String title) { this.title = title; }
	    public void setDescription(String description) { this.description = description; }
	    public void setPriority(int priority) { this.priority = priority; }
	    public void setCompleted(boolean completed) { this.completed = completed; }
	    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

	    @Override
	    public String toString() {
	        String status = completed ? "Complete" : "Pending";
	        String due = (dueDate != null) ? ", Due: " + dueDate : "";
	        return "Title: " + title + ", Priority: " + priority + ", Status: " + status + due + "\n" +
	               "  Description: " + description;
	    }
	}


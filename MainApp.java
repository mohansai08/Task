package Main;
import Model.Task;
import controller.TaskController;
import views.TaskView;
public class MainApp {
	   public static void main(String[] args) {
	        TaskView view = new TaskView();
	        TaskController controller = new TaskController(view);
	        controller.handleUserInput();
	    }
}

import java.util.ArrayList;
import java.util.List;

public class ToDoList {
    private List<Task> tasks = new ArrayList<>();
    public void addTask(String title,String deadline, String category){
        tasks.add(new Task(title,deadline,category));
        System.out.println("Task added Successfully");

    }
    public void viewTasks(){
        if(tasks.isEmpty()){
            System.out.println("No tasks Available");
            return;
        }
        int index = 1;
        for(Task task : tasks){
            System.out.println(index++ + ". " + task);
        }
    }
    public void markTaskCompleted(int index){
        if(index<=0 || index>tasks.size()){
            System.out.println("Invalid task number");
            return;
        }
        tasks.get(index-1).markCompleted();
        System.out.println("Task marked as completed");

    }
    public void deleteTask(int index){
        if(index<=0 || index>tasks.size()){
            System.out.println("Invalid Task number");
            return;
        }
        tasks.remove(index-1);
        System.out.println("Task deleted");
    }



}

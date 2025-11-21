import java.util.*;
public class Main{
    public static void main(String[] args) {
        ToDoList todo = new ToDoList();
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("\n====== TO-DO LIST MENU =====");
            System.out.println("1. Add Task");
            System.out.println("2.View Tasks");
            System.out.println("3. Mark as Completed");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.println("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1:
                    System.out.println("Enter task Title: ");
                    String title = sc.nextLine();
                    System.out.println("Enter deadline (dd/mm/yyyy): ");
                    String deadline = sc.nextLine();
                    System.out.println("Enter the category(Work/Personal/School): ");
                    String category = sc.nextLine();

                    todo.addTask(title,deadline,category);
                    break;
                case 2:
                    todo.viewTasks();
                    break;
                case 3:
                    System.out.println("Enter task number to mark completed: ");
                    int completeIndex = sc.nextInt();
                    todo.markTaskCompleted(completeIndex);
                    break;
                case 4:
                    System.out.println("Enter task number to delete: ");
                    int deleteIndex = sc.nextInt();
                    todo.deleteTask(deleteIndex);
                    break;
                case 5:
                    System.out.println("Exiting..Goodbye!!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");

            }

        }
    }
}
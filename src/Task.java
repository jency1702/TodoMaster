public class Task {
    private String title;
    private boolean completed;
    private String deadline;
    private String category;

    public Task(String title, String deadline,String category){
        this.title = title;
        this.deadline = deadline;
        this.category = category;
        this.completed = false;
    }
    public void markCompleted(){
        this.completed = true;
    }
    public String toString(){
        return "[" + (completed ? "✔":"✘") + "]" + title + "(Deadline: " + deadline + ",Category:" + category + ")";
    }
    public boolean isCompleted(){
        return completed;
    }
}

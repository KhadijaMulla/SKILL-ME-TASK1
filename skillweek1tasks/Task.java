
public class Task {

    private int id;
    private String title;
    private String priority;
    private boolean completed;

    // Constructor
    public Task(int id, String title, String priority) {
        this.id = id;
        this.title = title;
        this.priority = priority;
        this.completed = false;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getPriority() {
        return priority;
    }

    public boolean isCompleted() {
        return completed;
    }

    // Mark task as completed
    public void markCompleted() {
        completed = true;
    }

    // Display task details
    public void displayTask() {

        String status;

        if (completed) {
            status = "[DONE]";
        } else {
            status = "[PENDING]";
        }

        System.out.println(
            "ID: " + id +
            " | Title: " + title +
            " | Priority: " + priority +
            " | Status: " + status
        );
    }
}

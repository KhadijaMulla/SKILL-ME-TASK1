
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TaskList {

    private List<Task> tasks;
    private int nextId;

    // Constructor
    public TaskList() {
        tasks = new ArrayList<>();
        nextId = 1;
    }

    // Add new task
    public void addTask(String title, String priority) {

        Task task = new Task(nextId, title, priority);

        tasks.add(task);

        System.out.println(
            "Task added successfully! ID: " + nextId
        );

        nextId++;
    }

    // Complete task using ID
    public void completeTask(int id) {

        for (Task task : tasks) {

            if (task.getId() == id) {

                if (task.isCompleted()) {

                    System.out.println(
                        "This task is already completed!"
                    );

                } else {

                    task.markCompleted();

                    System.out.println(
                        "Task completed successfully!"
                    );
                }

                return;
            }
        }

        System.out.println(
            "Error: Task ID " + id + " not found!"
        );
    }

    // List all tasks
    public void listTasks() {

        if (tasks.isEmpty()) {

            System.out.println("No tasks available!");
            return;
        }

        System.out.println("\n========== YOUR TASKS ==========");

        // Show incomplete tasks first
        tasks.stream()
             .sorted(Comparator.comparing(Task::isCompleted))
             .forEach(Task::displayTask);

        System.out.println("================================");
    }
}

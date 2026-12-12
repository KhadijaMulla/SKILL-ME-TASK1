
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TaskList taskList = new TaskList();

        int choice = 0;

        System.out.println("=================================");
        System.out.println("       TASKFORGE MANAGER");
        System.out.println("    Personal Task Tracker");
        System.out.println("=================================");

        do {

            System.out.println("\n1. Add Task");
            System.out.println("2. List Tasks");
            System.out.println("3. Complete Task");
            System.out.println("4. Exit");

            System.out.print("\nEnter your choice: ");

            // Validate menu input
            if (!sc.hasNextInt()) {

                System.out.println(
                    "Invalid input! Please enter a number."
                );

                sc.nextLine();
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // Add Task
                case 1:

                    System.out.print("Enter task title: ");
                    String title = sc.nextLine().trim();

                    if (title.isEmpty()) {

                        System.out.println(
                            "Task title cannot be empty!"
                        );

                        break;
                    }

                    System.out.print(
                        "Enter priority (High/Medium/Low): "
                    );

                    String priority = sc.nextLine().trim();

                    if (!priority.equalsIgnoreCase("High") &&
                        !priority.equalsIgnoreCase("Medium") &&
                        !priority.equalsIgnoreCase("Low")) {

                        System.out.println(
                            "Invalid priority! Please enter High, Medium or Low."
                        );

                        break;
                    }

                    taskList.addTask(title, priority);
                    break;

                // List Tasks
                case 2:

                    taskList.listTasks();
                    break;

                // Complete Task
                case 3:

                    System.out.print(
                        "Enter task ID to complete: "
                    );

                    if (!sc.hasNextInt()) {

                        System.out.println("Invalid task ID!");

                        sc.nextLine();
                        break;
                    }

                    int id = sc.nextInt();
                    sc.nextLine();

                    taskList.completeTask(id);
                    break;

                // Exit
                case 4:

                    System.out.println(
                        "\nThank you for using TaskForge!"
                    );

                    System.out.println(
                        "Have a productive day!"
                    );

                    break;

                default:

                    System.out.println(
                        "Invalid choice! Please try again."
                    );
            }

        } while (choice != 4);

        sc.close();
    }
}

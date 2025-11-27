import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaskRepository repository = new TaskRepository();
        TaskService service = new TaskService(repository);
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println("\n=== Todo List ===");
            System.out.println("1. Add task");
            System.out.println("2. List all tasks");
            System.out.println("3. Mark task as DONE");
            System.out.println("4. Search tasks by text");
            System.out.println("5. List tasks sorted by status");
            System.out.println("6. Update task");
            System.out.println("7. Delete task");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1: // Add task
                    System.out.print("Enter title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter description: ");
                    String description = scanner.nextLine();
                    Task task = new Task(0, title, description, Status.NEW);
                    repository.add(task);
                    System.out.println("Task added!");
                    break;

                case 2: // List all tasks
                    List<Task> allTasks = repository.listAll();
                    if (allTasks.isEmpty()) {
                        System.out.println("No tasks found.");
                    } else {
                        allTasks.forEach(System.out::println);
                    }
                    break;

                case 3: // Mark task as DONE
                    System.out.print("Enter task ID to mark as DONE: ");
                    int doneId = scanner.nextInt();
                    scanner.nextLine();
                    if (service.changeToDone(doneId)) {
                        System.out.println("Task marked as DONE.");
                    } else {
                        System.out.println("Task not found.");
                    }
                    break;

                case 4: // Search tasks by text
                    System.out.print("Enter text to search: ");
                    String searchText = scanner.nextLine();
                    List<Task> foundTasks = service.findText(searchText);
                    if (foundTasks.isEmpty()) {
                        System.out.println("No matching tasks.");
                    } else {
                        foundTasks.forEach(System.out::println);
                    }
                    break;

                case 5: // List tasks sorted by status
                    List<Task> sortedTasks = service.listSortedByStatus();
                    sortedTasks.forEach(System.out::println);
                    break;

                case 6: // Update task
                    System.out.print("Enter task ID to update: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();
                    Task taskToUpdate = repository.getById(updateId);
                    if (taskToUpdate != null) {
                        System.out.print("Enter new title (leave empty to keep current): ");
                        String newTitle = scanner.nextLine();
                        if (!newTitle.isEmpty()) taskToUpdate.setTitle(newTitle);

                        System.out.print("Enter new description (leave empty to keep current): ");
                        String newDesc = scanner.nextLine();
                        if (!newDesc.isEmpty()) taskToUpdate.setDescription(newDesc);

                        System.out.print("Enter new status (NEW, IN_PROGRESS, DONE) or leave empty: ");
                        String newStatus = scanner.nextLine();
                        if (!newStatus.isEmpty()) {
                            try {
                                taskToUpdate.setStatus(Status.valueOf(newStatus.toUpperCase()));
                            } catch (IllegalArgumentException e) {
                                System.out.println("Invalid status! Keeping current status.");
                            }
                        }

                        repository.update(taskToUpdate);
                        System.out.println("Task updated successfully.");
                    } else {
                        System.out.println("Task not found.");
                    }
                    break;

                case 7: // Delete task
                    System.out.print("Enter task ID to delete: ");
                    int deleteId = scanner.nextInt();
                    scanner.nextLine();
                    if (repository.delete(deleteId)) {
                        System.out.println("Task deleted successfully.");
                    } else {
                        System.out.println("Task not found.");
                    }
                    break;


                case 0:
                    exit = true;
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }
}

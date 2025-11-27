import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TaskService {
    private TaskRepository repository;

    //constructor
    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    private boolean changeToDone(int id) {
        List<Task> tasks = repository.listAll();

        Task task = repository.getById(id);
        if (task == null)
            return false;


        task.setStatus(Status.DONE);
        return repository.update(task);

    }

    private List<Task> findText(String searchText) {
        List<Task> tasks = repository.listAll();
        List<Task> results = new ArrayList<>();
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getTitle().toLowerCase().contains(searchText.toLowerCase()) ||
                    tasks.get(i).getDescription().toLowerCase().contains(searchText.toLowerCase())

            )
                results.add(tasks.get(i));


        }
        return results;

    }

    private List<Task> listSortedByStatus() {
        List<Task> tasks = repository.listAll();
        tasks.sort(Comparator.comparing(Task::getStatus));
        return tasks;

    }
}

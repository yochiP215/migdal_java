import java.util.ArrayList;
import java.util.List;
import java.io.*;

public class TaskRepository {

    private List<Task> tasks;
    private final String FILE_NAME = "tasks.json";

    //constructor
    public TaskRepository() {
        tasks = new ArrayList<>();
        File file = new File(FILE_NAME);
        try {
            if (!file.exists()) {
                file.createNewFile();
                try (FileWriter writer = new FileWriter(file)) {
                    writer.write("[]"); //
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        loadFromFile();
    }


    private void loadFromFile() {
        tasks.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            StringBuilder json = new StringBuilder();
            while ((line = reader.readLine()) != null) {
                json.append(line);
            }
            String content = json.toString();
            if (content.isEmpty() || content.equals("[]")) return;

            // Removing square brackets
            content = content.substring(1, content.length() - 1);

            String[] items = content.split("\\},\\{");
            for (String item : items) {
                item = item.replace("{", "").replace("}", "");
                String[] fields = item.split(",");
                int id = 0;
                String title = "", description = "", status = "";
                for (String field : fields) {
                    String[] keyValue = field.split(":");
                    String key = keyValue[0].replace("\"", "").trim();
                    String value = keyValue[1].replace("\"", "").trim();
                    switch (key) {
                        case "id":
                            id = Integer.parseInt(value);
                            break;
                        case "title":
                            title = value;
                            break;
                        case "description":
                            description = value;
                            break;
                        case "status":
                            status = value;
                            break;
                    }
                }
                tasks.add(new Task(id, title, description, Status.valueOf(status)));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private void saveToFile() {
        try (FileWriter writer = new FileWriter(FILE_NAME)) {
            writer.write("[");
            for (int i = 0; i < tasks.size(); i++) {
                Task t = tasks.get(i);
                writer.write(String.format(
                        "{\"id\":%d,\"title\":\"%s\",\"description\":\"%s\",\"status\":\"%s\"}",
                        t.getId(), t.getTitle(), t.getDescription(), t.getStatus()
                ));
                if (i < tasks.size() - 1) writer.write(",");
            }
            writer.write("]");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void add(Task task) {
        tasks.add(task);
        saveToFile();
    }

    public boolean update(Task updatedTask) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId() == updatedTask.getId()) {
                tasks.set(i, updatedTask);
                saveToFile();
                return true;
            }
        }

        return false;
    }

    public boolean delete(int id) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId() == id) {
                tasks.remove(i);
                saveToFile();
                return true;
            }
        }
        return false;

    }

    public Task getById(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }

    public List<Task> listAll() {
        return new ArrayList<>(tasks);
    }

}

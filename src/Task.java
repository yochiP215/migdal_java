public class Task {
    //data members
    private int id;
    private String title;
    private String description;
    private Status status;

    //constructor
    public Task(int id, String title, String description, Status status) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
    }

    //getter & setter
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Status getStatus() {
        return status;
    }

    public void setId(int id) {
        this.id = id;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setStatus(Status status) {
        this.status = status;
    }


    @Override
    public String toString() {
        return "Task{id=" + id + ", title='" + title + "', description='" + description + "', status=" + status + "}";
    }
}

package ua.duikt.kpz.pr09.deadlock;

/** Дошка задач: ідентифікатор, назва і кількість задач на ній. */
public class TaskBoard {

    private final int id;
    private final String name;
    private int tasks;

    public TaskBoard(int id, String name, int tasks) {
        this.id = id;
        this.name = name;
        this.tasks = tasks;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getTasks() {
        return tasks;
    }

    void removeTask() {
        if (tasks == 0) {
            throw new IllegalStateException("На дошці " + name + " немає задач");
        }
        tasks--;
    }

    void addTask() {
        tasks++;
    }

    @Override
    public String toString() {
        return name + " (id " + id + "): " + tasks + " задач";
    }
}

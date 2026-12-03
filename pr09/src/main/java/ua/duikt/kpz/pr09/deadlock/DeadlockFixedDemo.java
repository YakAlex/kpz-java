package ua.duikt.kpz.pr09.deadlock;

/** Дослід 2 після виправлення: монітори захоплюються в порядку зростання id — програма завершується. */
public class DeadlockFixedDemo {

    public static void main(String[] args) throws InterruptedException {
        TaskBoard frontend = new TaskBoard(1, "Frontend", 10);
        TaskBoard backend = new TaskBoard(2, "Backend", 5);

        Thread t1 = new Thread(() -> move(frontend, backend), "move-Frontend-to-Backend");
        Thread t2 = new Thread(() -> move(backend, frontend), "move-Backend-to-Frontend");
        System.out.println("Було: " + frontend + "; " + backend);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Стало: " + frontend + "; " + backend);
        System.out.println("Разом задач: " + (frontend.getTasks() + backend.getTasks()));
    }

    private static void move(TaskBoard from, TaskBoard to) {
        try {
            TaskMover.moveTaskOrdered(from, to);
            System.out.println(Thread.currentThread().getName() + ": задачу перенесено");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

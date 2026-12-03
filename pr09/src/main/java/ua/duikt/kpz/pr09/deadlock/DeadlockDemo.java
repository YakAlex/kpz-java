package ua.duikt.kpz.pr09.deadlock;

/** Дослід 2: два потоки одночасно переносять задачу в протилежних напрямках — програма зависає. */
public class DeadlockDemo {

    public static void main(String[] args) throws InterruptedException {
        TaskBoard frontend = new TaskBoard(1, "Frontend", 10);
        TaskBoard backend = new TaskBoard(2, "Backend", 5);

        Thread t1 = new Thread(() -> move(frontend, backend), "move-Frontend-to-Backend");
        Thread t2 = new Thread(() -> move(backend, frontend), "move-Backend-to-Frontend");
        System.out.println("PID " + ProcessHandle.current().pid() + ": старт переносів");
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Завершено: " + frontend + "; " + backend);
    }

    private static void move(TaskBoard from, TaskBoard to) {
        try {
            TaskMover.moveTask(from, to);
            System.out.println(Thread.currentThread().getName() + ": задачу перенесено");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

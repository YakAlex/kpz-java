package ua.duikt.kpz.pr09.deadlock;

/** Перенесення однієї задачі з дошки на дошку. */
public final class TaskMover {

    private TaskMover() {
    }

    /**
     * Захоплює монітор джерела, чекає 50 мс, потім монітор приймача.
     * Два потоки з протилежними напрямками блокують один одного.
     */
    public static void moveTask(TaskBoard from, TaskBoard to) throws InterruptedException {
        synchronized (from) {
            Thread.sleep(50);
            synchronized (to) {
                from.removeTask();
                to.addTask();
            }
        }
    }

    /**
     * Виправлення: монітори завжди захоплюються в порядку зростання id,
     * незалежно від напрямку перенесення, тому циклу очікування бути не може.
     */
    public static void moveTaskOrdered(TaskBoard from, TaskBoard to) throws InterruptedException {
        TaskBoard first = from.getId() < to.getId() ? from : to;
        TaskBoard second = first == from ? to : from;
        synchronized (first) {
            Thread.sleep(50);
            synchronized (second) {
                from.removeTask();
                to.addTask();
            }
        }
    }
}

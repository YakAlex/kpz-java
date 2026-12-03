package ua.duikt.kpz.pr09.race;

/** Лічильник закритих задач спринту без синхронізації (варіант 2). */
public class ClosedTasksCounter {

    private int closed;

    /** Збільшує лічильник на 1: читання поля, +1, запис — три окремі кроки. */
    public void close() {
        closed++;
    }

    public int get() {
        return closed;
    }
}

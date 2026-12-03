package ua.duikt.kpz.pr09.race;

/** Той самий лічильник, але метод close() позначено synchronized. */
public class SyncClosedTasksCounter {

    private int closed;

    /** Лише один потік за раз виконує close() на цьому об'єкті. */
    public synchronized void close() {
        closed++;
    }

    public synchronized int get() {
        return closed;
    }
}

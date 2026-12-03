package ua.duikt.kpz.pr09.race;

/**
 * Дослід 1. N = 16 потоків, кожен M = 25000 разів закриває задачу спринту.
 * Три запуски з лічильником без синхронізації і три — з synchronized.
 */
public class RaceDemo {

    static final int N = 16;
    static final int M = 25_000;

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Очікувано: " + N + " × " + M + " = " + N * M);

        System.out.println("без синхронізації:");
        for (int run = 1; run <= 3; run++) {
            ClosedTasksCounter counter = new ClosedTasksCounter();
            runThreads(counter::close);
            System.out.println("  запуск " + run + ": " + counter.get() + " / " + N * M);
        }

        System.out.println("synchronized:");
        for (int run = 1; run <= 3; run++) {
            SyncClosedTasksCounter counter = new SyncClosedTasksCounter();
            runThreads(counter::close);
            System.out.println("  запуск " + run + ": " + counter.get() + " / " + N * M);
        }
    }

    /** Створює N потоків, кожен викликає close M разів; чекає завершення всіх через join(). */
    private static void runThreads(Runnable close) throws InterruptedException {
        Thread[] threads = new Thread[N];
        for (int i = 0; i < N; i++) {
            threads[i] = new Thread(() -> {
                for (int k = 0; k < M; k++) {
                    close.run();
                }
            }, "closer-" + i);
        }
        for (Thread t : threads) {
            t.start();
        }
        for (Thread t : threads) {
            t.join();
        }
    }
}

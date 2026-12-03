package ua.duikt.kpz.pr06;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Дослід 1. Узагальнення ===");
        GenericsDemo.run();

        System.out.println();
        System.out.println("=== Дослід 2. Колекції на " + CollectionsBenchmark.SIZE + " елементах, "
                + CollectionsBenchmark.OPS + " операцій ===");
        CollectionsBenchmark.run();
        CollectionsBenchmark.removeDuringIteration();

        System.out.println();
        System.out.println("=== Дослід 3. equals і hashCode у HashSet ===");
        EqualsHashCodeDemo.run();
    }
}

package ua.duikt.kpz.pr06;

import java.util.ArrayList;
import java.util.List;

/** Дослід 1: узагальнений клас і метод, версія на Object, wildcard. */
public class GenericsDemo {

    // узагальнений метод: список будь-якого типу
    static <T> T last(List<T> list) {
        return list.isEmpty() ? null : list.get(list.size() - 1);
    }

    // ? extends Number - приймає List<Integer>, List<Double> і List<Number>
    static double total(List<? extends Number> numbers) {
        double sum = 0;
        for (Number n : numbers) {
            sum += n.doubleValue();
        }
        return sum;
    }

    public static void run() {
        Box<Issue> box = new Box<>();
        box.put(new Issue("KPZ-1", "Налаштувати Maven", 3));
        Issue fromBox = box.get();                         // приведення не потрібне
        System.out.println("  Box<Issue>.get(): " + fromBox);
        // box.put("abc");   // НЕ компілюється — див. compile-errors/GenericBoxProbe.java

        ObjectBox objBox = new ObjectBox();
        objBox.put("abc");                                 // компілюється: приймає будь-який Object
        try {
            Issue wrong = (Issue) objBox.get();            // помилка лише під час виконання
            System.out.println("  " + wrong);
        } catch (ClassCastException e) {
            System.out.println("  ObjectBox: " + e);
        }

        List<Issue> issues = List.of(new Issue("KPZ-1", "Maven", 3), new Issue("KPZ-2", "JUnit", 5));
        List<String> names = List.of("Оля", "Петро", "Ірина");
        System.out.println("  last(List<Issue>)  = " + last(issues));
        System.out.println("  last(List<String>) = " + last(names));

        List<Integer> ints = new ArrayList<>(List.of(3, 5, 8));
        List<Double> doubles = List.of(1.5, 2.5);
        List<Number> numbers = List.of(1, 2.5, 13L);
        System.out.println("  total(List<Integer>) = " + total(ints));
        System.out.println("  total(List<Double>)  = " + total(doubles));
        System.out.println("  total(List<Number>)  = " + total(numbers));
    }
}

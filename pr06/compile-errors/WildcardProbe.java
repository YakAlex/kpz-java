package ua.duikt.kpz.pr06;

import java.util.List;

/** Дослід 1: метод з параметром List<Number> і виклик зі списком List<Integer>. */
public class WildcardProbe {
    static double total(List<Number> numbers) {
        double sum = 0;
        for (Number n : numbers) {
            sum += n.doubleValue();
        }
        return sum;
    }

    void probe() {
        List<Integer> ints = List.of(3, 5, 8);
        total(ints);
    }
}

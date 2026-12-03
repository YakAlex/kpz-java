package ua.duikt.kpz.pr07;

import java.util.ArrayList;
import java.util.List;

/** Дослід 1: спроба порахувати порівняння, змінюючи локальну змінну всередині лямбди. */
public class LambdaCounterProbe {
    void probe(List<Task> source) {
        List<Task> list = new ArrayList<>(source);
        int calls = 0;
        list.sort((a, b) -> {
            calls++;
            return Integer.compare(a.storyPoints(), b.storyPoints());
        });
    }
}

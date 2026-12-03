package ua.duikt.kpz.pr07;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Stream;

public class Main {

    // варіант 2: задачі з оцінкою не менше 5 story points
    static final int THRESHOLD = 5;

    static List<Task> tasks() {
        return List.of(
                new Task("KPZ-101", "Налаштувати Maven", 3),
                new Task("KPZ-102", "Модель групи студентів", 8),
                new Task("KPZ-103", "Конвертер температур", 2),
                new Task("KPZ-104", "Ієрархія медіаконтенту", 5),
                new Task("KPZ-105", "Генератор звітів", 13),
                new Task("KPZ-106", "Утиліта імпорту", 8),
                new Task("KPZ-107", "Сховище записів", 1),
                new Task("KPZ-108", "Тести JUnit", 5),
                new Task("KPZ-109", "Документація README", 1));
    }

    public static void main(String[] args) {
        List<Task> source = tasks();
        System.out.println("Вихідний список: " + source);

        System.out.println();
        System.out.println("=== Дослід 1. Сортування за story points трьома способами ===");
        List<Task> anon = new ArrayList<>(source);
        anon.sort(new Comparator<Task>() {
            @Override
            public int compare(Task a, Task b) {
                return Integer.compare(a.storyPoints(), b.storyPoints());
            }
        });
        System.out.println("  анонімний клас:            " + anon);

        List<Task> lambda = new ArrayList<>(source);
        lambda.sort((a, b) -> Integer.compare(a.storyPoints(), b.storyPoints()));
        System.out.println("  лямбда-вираз:              " + lambda);

        List<Task> byRef = new ArrayList<>(source);
        byRef.sort(Comparator.comparingInt(Task::storyPoints));
        System.out.println("  Comparator.comparingInt:   " + byRef);
        System.out.println("  однаковий порядок: " + (anon.equals(lambda) && lambda.equals(byRef)));
        // int calls = 0;  lambda.sort((a, b) -> { calls++; ... });  — НЕ компілюється (compile-errors/LambdaCounterProbe.java)

        System.out.println();
        System.out.println("=== Дослід 2. Цикл проти Stream API ===");
        System.out.println("  цикл:  " + sumWithLoop(source));
        int streamSum = source.stream()
                .filter(t -> t.storyPoints() >= THRESHOLD)
                .mapToInt(Task::storyPoints)
                .sum();
        System.out.println("  потік: " + streamSum);

        System.out.println("  з термінальною операцією:");
        int withTerminal = source.stream()
                .filter(t -> t.storyPoints() >= THRESHOLD)
                .peek(t -> System.out.println("    peek " + t))
                .mapToInt(Task::storyPoints)
                .sum();
        System.out.println("  сума = " + withTerminal);

        System.out.println("  без термінальної операції:");
        Stream<Task> pipeline = source.stream()
                .filter(t -> t.storyPoints() >= THRESHOLD)
                .peek(t -> System.out.println("    peek " + t));
        System.out.println("  конвеєр збережено у змінну Stream<Task> (створено), peek не надрукував жодного рядка");

        System.out.println();
        System.out.println("=== Дослід 3. Optional ===");
        Optional<Task> none = source.stream()
                .filter(t -> t.storyPoints() > 100)
                .findFirst();
        System.out.println("  пошук задачі > 100 SP: " + none);
        try {
            System.out.println("  none.get() = " + none.get());
        } catch (NoSuchElementException e) {
            System.out.println("  none.get() -> " + e);
        }
        System.out.println("  пошук без результату: " + none.map(Task::key).orElse("не знайдено"));

        Optional<Task> found = source.stream()
                .filter(t -> t.storyPoints() >= THRESHOLD)
                .findFirst();
        System.out.println("  пошук задачі >= " + THRESHOLD + " SP: " + found);
        System.out.println("  пошук за умовою досліду 2: " + found.map(Task::key).orElse("не знайдено"));
    }

    // те саме циклом
    static int sumWithLoop(List<Task> tasks) {
        int sum = 0;
        for (Task t : tasks) {
            if (t.storyPoints() >= THRESHOLD) {
                sum += t.storyPoints();
            }
        }
        return sum;
    }
}

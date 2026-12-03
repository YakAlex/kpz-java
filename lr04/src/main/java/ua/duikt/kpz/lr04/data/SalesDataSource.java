package ua.duikt.kpz.lr04.data;

import java.util.List;

/** Джерело даних: продажі книгарні за тиждень. */
public class SalesDataSource implements DataSource {

    @Override
    public String name() {
        return "продажі книгарні";
    }

    @Override
    public ReportData load() {
        return new ReportData("Продажі за тиждень",
                List.of("Товар", "Кількість", "Сума, грн"),
                List.of(
                        List.of("Effective Java", "4", "5200"),
                        List.of("Clean Code", "6", "4680"),
                        List.of("Head First Java", "3", "2850"),
                        List.of("Spring in Action", "2", "3100"),
                        List.of("Java Concurrency", "1", "1450"),
                        List.of("Refactoring", "5", "5750"),
                        List.of("Design Patterns, \"GoF\"", "2", "2400")));
    }
}

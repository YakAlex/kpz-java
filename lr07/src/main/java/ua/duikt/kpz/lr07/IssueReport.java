package ua.duikt.kpz.lr07;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;

/** Аналітичний звіт за задачами трекера. Уся обробка записана через Stream API. */
public final class IssueReport {

    /** Показник топ-5: більше story points — вище; за однакового показника — за ключем. */
    static final Comparator<Issue> TOP_ORDER =
            Comparator.comparingInt(Issue::storyPoints).reversed().thenComparing(Issue::key);

    private final int fileLines;
    private final List<Issue> issues;

    private IssueReport(int fileLines, List<Issue> issues) {
        this.fileLines = fileLines;
        this.issues = issues;
    }

    /** Кожен рядок перетворюється на об'єкт; повтори рядків прибирає distinct(). */
    public static IssueReport load(Path file) throws IOException {
        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        List<String> data = lines.stream()
                .skip(1)                                   // заголовок
                .filter(line -> !line.isBlank())
                .toList();
        List<Issue> unique = data.stream()
                .map(Issue::parse)
                .distinct()                                // однакові записи (equals record) лишаються одним
                .toList();
        return new IssueReport(data.size(), unique);
    }

    public int fileLines() {
        return fileLines;
    }

    public int uniqueCount() {
        return issues.size();
    }

    /** Статус -> (кількість, сума story points); TreeMap упорядковує статуси за алфавітом. */
    public Map<String, IntSummaryStatistics> byStatus() {
        return issues.stream()
                .collect(Collectors.groupingBy(Issue::status, TreeMap::new,
                        Collectors.summarizingInt(Issue::storyPoints)));
    }

    public List<Issue> top(int n) {
        return issues.stream()
                .sorted(TOP_ORDER)
                .limit(n)
                .toList();
    }

    public Optional<Issue> find(String key) {
        return issues.stream()
                .filter(issue -> issue.key().equals(key))
                .findFirst();
    }

    /** Текст звіту з трьох частин. */
    public String render(String searchKey) {
        String statuses = byStatus().entrySet().stream()
                .map(e -> String.format("  %-12s %2d  %3d SP", e.getKey(), e.getValue().getCount(), e.getValue().getSum()))
                .collect(Collectors.joining("\n"));
        String top = top(5).stream()
                .map(i -> String.format("  %2d SP  %-9s %-12s %s", i.storyPoints(), i.key(), i.status(), i.assignee()))
                .collect(Collectors.joining("\n"));
        String search = find(searchKey).map(Issue::describe).orElse("не знайдено");
        return "Рядків у файлі: " + fileLines + ", унікальних записів: " + uniqueCount() + "\n"
                + "Статуси (кількість задач, сума story points):\n" + statuses + "\n"
                + "Топ-5 за story points:\n" + top + "\n"
                + "Пошук " + searchKey + ": " + search;
    }
}

package ua.duikt.kpz.lr07;

import java.io.IOException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

// Звіт трекера задач (варіант 2): java -jar report.jar <файл задач> <ключ для пошуку>
public class Main {

    public static void main(String[] args) {
        int code = run(args);
        if (code != 0) {
            System.exit(code);
        }
    }

    static int run(String[] args) {
        if (args.length != 2) {
            System.out.println("Використання: java -jar report.jar <файл задач> <ключ для пошуку>");
            return 2;
        }
        try {
            System.out.println(IssueReport.load(Path.of(args[0])).render(args[1]));
            return 0;
        } catch (NoSuchFileException e) {
            System.out.println("Помилка: файл " + args[0] + " не знайдено");
            return 1;
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
            return 1;
        }
    }
}

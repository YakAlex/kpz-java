package ua.duikt.kpz.lr05;

import java.nio.file.Path;

// Утиліта імпорту залишків товарів (варіант 2)
// java -jar importer.jar <вхідний файл> <файл звіту>
public class Main {

    // у консоль - не більше 15 відхилених рядків, у файл звіту - усі
    private static final int CONSOLE_LIMIT = 15;

    public static void main(String[] args) {
        int code = run(args);
        if (code != 0) {
            System.exit(code);
        }
    }

    // код завершення: 0 - успіх, 1 - помилка файлу, 2 - неправильні аргументи
    static int run(String[] args) {
        if (args.length != 2) {
            System.out.println("Використання: java -jar importer.jar <вхідний файл> <файл звіту>");
            return 2;
        }
        Path input = Path.of(args[0]);
        Path output = Path.of(args[1]);
        try {
            long start = System.nanoTime();
            ImportResult result = StockImporter.importFile(input);
            StockImporter.writeReport(result, output);
            long ms = (System.nanoTime() - start) / 1_000_000;

            int shown = 0;
            for (String reason : result.rejected()) {
                if (shown++ == CONSOLE_LIMIT) {
                    System.out.println("... ще " + (result.rejectedCount() - CONSOLE_LIMIT)
                            + " (повний перелік у файлі звіту)");
                    break;
                }
                System.out.println(reason);
            }
            System.out.println("Імпортовано: " + result.imported() + ", відхилено: " + result.rejectedCount()
                    + ". Загальна вартість залишків: " + result.totalValue() + " грн.");
            System.out.println("Звіт записано у " + output + " (" + ms + " мс)");
            return 0;
        } catch (ImportException e) {
            System.out.println("Помилка: " + e.fullMessage());
            return 1;
        }
    }
}

package ua.duikt.kpz.lr05;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

public class StockImporter {

    // читаємо рядок за рядком - файл цілком у пам'ять не завантажується
    public static ImportResult importFile(Path input) throws ImportException {
        ImportResult result = new ImportResult(input.toString());
        try (BufferedReader reader = Files.newBufferedReader(input, StandardCharsets.UTF_8)) {
            String line = reader.readLine();          // рядок 1 — заголовок
            int lineNumber = 1;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                try {
                    result.accept(StockLineParser.parse(line, lineNumber));
                } catch (InvalidRecordException e) {
                    result.reject(e);
                }
            }
        } catch (NoSuchFileException e) {
            throw new ImportException("файл " + input + " не знайдено", e);
        } catch (IOException e) {
            throw new ImportException("не вдалося прочитати файл " + input, e);
        }
        return result;
    }

    public static void writeReport(ImportResult result, Path output) throws ImportException {
        try (BufferedWriter writer = Files.newBufferedWriter(output, StandardCharsets.UTF_8)) {
            writer.write("Звіт імпорту залишків товарів");
            writer.newLine();
            writer.write("Вхідний файл: " + result.source());
            writer.newLine();
            writer.write("Кількість позицій: " + result.imported());
            writer.newLine();
            writer.write("Загальна вартість залишків: " + result.totalValue() + " грн");
            writer.newLine();
            writer.write("Відхилено рядків: " + result.rejectedCount());
            writer.newLine();
            for (String reason : result.rejected()) {
                writer.write("  " + reason);
                writer.newLine();
            }
        } catch (IOException e) {
            throw new ImportException("не вдалося записати звіт у " + output, e);
        }
    }
}

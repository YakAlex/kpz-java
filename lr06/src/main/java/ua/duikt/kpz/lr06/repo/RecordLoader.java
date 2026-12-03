package ua.duikt.kpz.lr06.repo;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

// Завантажує файл «заголовок + рядки через ;» у сховище
public class RecordLoader {

    // перетворює поля рядка на запис потрібного типу
    public interface LineParser<T> {
        T parse(String[] fields);
    }

    // повертає кількість рядків даних у файлі (без заголовка)
    public static <K extends Comparable<K>, T extends Keyed<K>> int load(
            Path file, int fieldCount, LineParser<T> parser, Repository<K, T> repository) throws IOException {
        int lines = 0;
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            reader.readLine();                                   // заголовок
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                lines++;
                String[] fields = line.split(";", -1);
                if (fields.length != fieldCount) {
                    throw new IOException(file + ", рядок " + (lines + 1) + ": очікувалось "
                            + fieldCount + " полів, отримано " + fields.length);
                }
                repository.put(parser.parse(fields));
            }
        }
        return lines;
    }
}

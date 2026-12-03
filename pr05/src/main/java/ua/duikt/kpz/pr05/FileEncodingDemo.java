package ua.duikt.kpz.pr05;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/** Дослід 3: незакритий потік, try-with-resources і явне кодування. */
public class FileEncodingDemo {

    private static final List<String> LINES = List.of(
            "артикул;кількість",
            "SKU-101;12",
            "Папір офісний А4;35",
            "Ручка гелева синя;140");

    /** Запис без close(): дані лишаються в буфері BufferedWriter і не потрапляють у файл. */
    static void writeWithoutClose(Path file) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(file.toFile(), StandardCharsets.UTF_8));
        for (String line : LINES) {
            writer.write(line);
            writer.newLine();
        }
        // writer.close() навмисно не викликано
    }

    /** try-with-resources закриває потік автоматично, навіть якщо всередині станеться виняток. */
    static void writeWithResources(Path file) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file.toFile(), StandardCharsets.UTF_8))) {
            for (String line : LINES) {
                writer.write(line);
                writer.newLine();
            }
        }
    }

    static void printFile(Path file, Charset charset) throws IOException {
        System.out.println("  читання як " + charset.name() + ":");
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file.toFile()), charset))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println("    " + line);
            }
        }
    }

    public static void run() throws IOException {
        Path dir = Path.of("target", "pr05-files");
        Files.createDirectories(dir);
        Path unclosed = dir.resolve("stock-unclosed.txt");
        Path closed = dir.resolve("stock-closed.txt");

        System.out.println("--- запис без close() ---");
        writeWithoutClose(unclosed);
        System.out.println("  розмір " + unclosed + ": " + Files.size(unclosed) + " байт");

        System.out.println("--- запис у try-with-resources ---");
        writeWithResources(closed);
        System.out.println("  розмір " + closed + ": " + Files.size(closed) + " байт");

        System.out.println("--- читання з різним кодуванням ---");
        printFile(closed, StandardCharsets.UTF_8);
        printFile(closed, Charset.forName("windows-1251"));
    }
}

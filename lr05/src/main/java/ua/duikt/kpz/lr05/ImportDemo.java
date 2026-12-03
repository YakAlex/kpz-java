package ua.duikt.kpz.lr05;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Демонстраційний запуск утиліти на всіх файлах варіанта та на неіснуючому файлі
 * (зручно запускати з IDE без налаштування аргументів). Робоча тека — lr05.
 */
public class ImportDemo {

    public static void main(String[] args) throws IOException {
        Files.createDirectories(Path.of("reports"));
        String[][] runs = {
                {"files/v2_correct.txt", "reports/v2_correct_report.txt"},
                {"files/v2_damaged.txt", "reports/v2_damaged_report.txt"},
                {"files/v2_large.txt", "reports/v2_large_report.txt"},
                {"files/nofile.txt", "reports/nofile_report.txt"},
        };
        for (String[] run : runs) {
            System.out.println("> java -jar importer.jar " + run[0] + " " + run[1]);
            int code = Main.run(run);
            System.out.println("(код завершення " + code + ")");
            System.out.println();
        }
    }
}

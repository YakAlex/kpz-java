package ua.duikt.kpz.pr05;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

/** Дослід 1: перевірювані та неперевірювані винятки, порядок catch, finally. */
public class CheckedUncheckedDemo {

    /** Спосіб 1: перевірюваний виняток обробляється на місці через try-catch. */
    static void readFirstChar(String path) {
        FileReader reader = null;
        try {
            reader = new FileReader(path);          // кидає FileNotFoundException (перевірюваний)
            System.out.println("  відкрито " + path + ", перший символ: '" + (char) reader.read() + "'");
        } catch (FileNotFoundException e) {
            System.out.println("  catch FileNotFoundException: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("  catch IOException: " + e.getMessage());
        } finally {
            System.out.println("  finally: виконано для " + path);
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException ignored) {
                    // помилка закриття тут не важлива для досліду
                }
            }
        }
    }

    /** Спосіб 2: метод не обробляє виняток, а оголошує його через throws — обробляє той, хто викликає. */
    static int countLines(String path) throws IOException {
        int lines = 0;
        try (FileReader reader = new FileReader(path)) {
            int ch;
            while ((ch = reader.read()) != -1) {
                if (ch == '\n') {
                    lines++;
                }
            }
        }
        return lines;
    }

    /** finally виконується і після нормального завершення, і після винятку. */
    static int averagePerItem(int total, int items) {
        try {
            return total / items;                   // ArithmeticException, якщо items == 0
        } finally {
            System.out.println("  finally: averagePerItem(" + total + ", " + items + ")");
        }
    }

    public static void run() {
        System.out.println("--- try-catch для перевірюваного винятку ---");
        readFirstChar("files/stock.txt");
        readFirstChar("files/missing.txt");

        System.out.println("--- throws: обробка у викликаючому коді ---");
        for (String path : new String[]{"files/stock.txt", "files/missing.txt"}) {
            try {
                System.out.println("  " + path + ": рядків " + countLines(path));
            } catch (IOException e) {
                System.out.println("  " + path + ": " + e.getClass().getSimpleName() + " — " + e.getMessage());
            }
        }

        System.out.println("--- finally з неперевірюваним винятком ---");
        System.out.println("  результат: " + averagePerItem(19, 3));
        try {
            averagePerItem(19, 0);
        } catch (ArithmeticException e) {
            System.out.println("  catch ArithmeticException: " + e.getMessage());
        }
    }
}

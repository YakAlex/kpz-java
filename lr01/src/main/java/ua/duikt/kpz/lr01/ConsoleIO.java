package ua.duikt.kpz.lr01;

import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

// Введення-виведення в UTF-8 і перевірка чисел без винятків (hasNextInt / hasNextDouble)
public class ConsoleIO {

    private final Scanner in;
    private final PrintStream out;
    private boolean bomChecked;

    public ConsoleIO() {
        switchWindowsConsoleToUtf8();
        this.out = new PrintStream(new FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8);
        // Locale.ROOT - дробова частина через крапку
        this.in = new Scanner(System.in, StandardCharsets.UTF_8).useLocale(Locale.ROOT);
    }

    public void println(String text) {
        out.println(text);
    }

    public void print(String text) {
        out.print(text);
        out.flush();
    }

    // PowerShell додає на початок введення BOM (U+FEFF), пропускаємо його один раз
    private void skipBomOnce() {
        if (!bomChecked) {
            bomChecked = true;
            in.skip("\uFEFF?");
        }
    }

    // null - якщо введення закінчилося
    public Integer readInt(String prompt, int min, int max) {
        while (true) {
            print(prompt);
            skipBomOnce();
            if (!in.hasNext()) {
                return null;
            }
            if (in.hasNextInt()) {
                int value = in.nextInt();
                if (value >= min && value <= max) {
                    return value;
                }
                println("Помилка: введіть число від " + min + " до " + max + ". Спробуйте ще раз.");
            } else {
                println("Помилка: «" + in.next() + "» не є цілим числом. Спробуйте ще раз.");
            }
        }
    }

    public Double readDouble(String prompt) {
        while (true) {
            print(prompt);
            skipBomOnce();
            if (!in.hasNext()) {
                return null;
            }
            if (in.hasNextDouble()) {
                return in.nextDouble();
            }
            println("Помилка: «" + in.next() + "» не є числом (дробову частину відділяйте крапкою). Спробуйте ще раз.");
        }
    }

    // консоль Windows за замовчуванням у cp866, перемикаємо її на UTF-8 (65001)
    private static void switchWindowsConsoleToUtf8() {
        if (!System.getProperty("os.name", "").startsWith("Windows") || System.console() == null) {
            return;
        }
        try {
            new ProcessBuilder("cmd", "/c", "chcp 65001 >nul").inheritIO().start().waitFor();
        } catch (Exception e) {
            // не вдалося - працюємо далі
        }
    }
}

package ua.duikt.kpz.pr05;

import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {
        System.out.println("=== Дослід 1. Перевірювані й неперевірювані винятки ===");
        CheckedUncheckedDemo.run();

        System.out.println();
        System.out.println("=== Дослід 2. Власний виняток InvalidQuantityException ===");
        CustomExceptionDemo.run();

        System.out.println();
        System.out.println("=== Дослід 3. Файли, закриття потоку, кодування ===");
        FileEncodingDemo.run();
    }
}

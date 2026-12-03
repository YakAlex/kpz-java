package ua.duikt.kpz.pr05;

import java.io.FileReader;

/** Дослід 1: виклик методу з перевірюваним винятком без try-catch і без throws. */
public class UnhandledCheckedProbe {
    void open() {
        FileReader reader = new FileReader("files/stock.txt");
    }
}

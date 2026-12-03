package ua.duikt.kpz.pr05;

import java.io.FileReader;
import java.io.IOException;

/** Дослід 1: загальніший catch (Exception) стоїть перед вужчим catch (IOException). */
public class CatchOrderProbe {
    void open() {
        try {
            new FileReader("files/stock.txt").close();
        } catch (Exception e) {
            System.out.println("Exception");
        } catch (IOException e) {
            System.out.println("IOException");
        }
    }
}

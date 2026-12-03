package ua.duikt.kpz.pr03;

/** Похідний клас без явного super(...): компілятор вставляє super(), якого в Animal немає. */
public class NoSuperCall extends Animal {
    public NoSuperCall(String name, int age) {
        System.out.println("конструктор без super(...)");
    }
}

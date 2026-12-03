package ua.duikt.kpz.pr03;

/** Базовий клас ієрархії (варіант 2). Має лише конструктор з параметрами. */
public class Animal {

    /** Поле з таким самим ім'ям оголошене і в похідних класах (дослід 3). */
    public String label = "базове поле Animal";

    protected final String name;
    protected final int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("  [Animal] конструктор: name=" + name + ", age=" + age);
    }

    /** Метод, який перевизначають похідні класи (дослід 1 і 3). */
    public String describe() {
        return "Тварина " + name + ", " + age + " р.";
    }

    public String sound() {
        return "...";
    }
}

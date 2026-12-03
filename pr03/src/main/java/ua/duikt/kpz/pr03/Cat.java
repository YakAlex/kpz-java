package ua.duikt.kpz.pr03;

public class Cat extends Animal {

    public String label = "поле Cat";

    private final boolean indoor;

    public Cat(String name, int age, boolean indoor) {
        super(name, age);
        this.indoor = indoor;
        System.out.println("  [Cat] конструктор: indoor=" + indoor);
    }

    @Override
    public String describe() {
        return super.describe() + "; кіт, " + (indoor ? "домашній" : "вуличний");
    }

    @Override
    public String sound() {
        return "Мяу!";
    }
}

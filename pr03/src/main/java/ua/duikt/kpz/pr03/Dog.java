package ua.duikt.kpz.pr03;

public class Dog extends Animal {

    /** Приховує (hides) поле label базового класу — це НЕ перевизначення. */
    public String label = "поле Dog";

    private final String breed;

    public Dog(String name, int age, String breed) {
        super(name, age);   // обов'язковий виклик: в Animal немає конструктора без аргументів
        this.breed = breed;
        System.out.println("  [Dog] конструктор: breed=" + breed);
    }

    @Override
    public String describe() {
        // super.describe() — виклик батьківської версії методу
        return super.describe() + "; собака породи " + breed;
    }

    @Override
    public String sound() {
        return "Гав!";
    }
}

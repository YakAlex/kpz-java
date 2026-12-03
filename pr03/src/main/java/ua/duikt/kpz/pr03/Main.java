package ua.duikt.kpz.pr03;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Дослід 1. @Override і super ===");
        Animal plain = new Animal("Безіменна", 3);
        Dog rex = new Dog("Рекс", 5, "вівчарка");
        System.out.println("Animal.describe(): " + plain.describe());
        System.out.println("Dog.describe():    " + rex.describe());
        System.out.println("Animal.sound(): " + plain.sound() + " | Dog.sound(): " + rex.sound());

        System.out.println();
        System.out.println("=== Дослід 2. Порядок конструкторів ===");
        System.out.println("Animal a = new Cat(\"Мурка\", 2, true):");
        Animal a = new Cat("Мурка", 2, true);
        System.out.println("тип посилання: Animal, фактичний клас об'єкта: " + a.getClass().getSimpleName());
        // Cat c = new Animal("Мурка", 2);   // НЕ компілюється — див. compile-errors/DowncastProbe.java

        System.out.println();
        System.out.println("=== Дослід 3. Поле за типом посилання, метод за типом об'єкта ===");
        Animal ref = new Dog("Бім", 7, "сетер");
        Dog dogRef = (Dog) ref;
        System.out.println("Animal ref = new Dog(...)");
        System.out.println("  ref.label       -> " + ref.label);
        System.out.println("  ref.describe()  -> " + ref.describe());
        System.out.println("  ((Dog) ref).label -> " + dogRef.label);
        System.out.println("  ((Dog) ref).describe() -> " + dogRef.describe());

        System.out.println();
        System.out.println("=== Поліморфний обхід масиву Animal[] ===");
        Animal[] zoo = { plain, rex, a, ref };
        for (Animal x : zoo) {
            System.out.println("  " + x.getClass().getSimpleName() + ": label=\"" + x.label
                    + "\", sound()=" + x.sound());
        }
    }
}

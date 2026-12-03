package ua.duikt.kpz.pr03;

/** Спроба присвоїти посиланню похідного типу об'єкт базового класу. */
public class DowncastProbe {
    void probe() {
        Cat c = new Animal("Мурка", 2);
    }
}

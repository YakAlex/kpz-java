package ua.duikt.kpz.pr06;

/** Дослід 1: спроба покласти в Box<Issue> значення іншого типу. */
public class GenericBoxProbe {
    void probe() {
        Box<Issue> box = new Box<>();
        box.put("abc");
    }
}

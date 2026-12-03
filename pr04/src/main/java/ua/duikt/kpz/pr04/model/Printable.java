package ua.duikt.kpz.pr04.model;

public interface Printable {

    void print();

    /** default-метод з такою самою сигнатурою є і в Exportable (дослід 2). */
    default String describe() {
        return "придатний до друку";
    }
}

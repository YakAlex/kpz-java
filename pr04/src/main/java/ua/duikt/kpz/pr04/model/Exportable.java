package ua.duikt.kpz.pr04.model;

public interface Exportable {

    String export(String format);

    default String describe() {
        return "придатний до експорту";
    }
}

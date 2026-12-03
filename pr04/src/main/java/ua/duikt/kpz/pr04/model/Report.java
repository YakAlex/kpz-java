package ua.duikt.kpz.pr04.model;

/** Звіт: похідний від Document і реалізує обидва інтерфейси. */
public class Report extends Document implements Printable, Exportable {

    private final int pages;

    public Report(String title, String author, int pages) {
        super(title, author);
        this.pages = pages;
    }

    @Override
    public String body() {
        return "звіт на " + pages + " с.";
    }

    @Override
    public void print() {
        System.out.println("  [друк] " + header() + " — " + body());
    }

    @Override
    public String export(String format) {
        return getTitle().replace(' ', '_') + "." + format.toLowerCase();
    }

    // обидва інтерфейси мають default describe(), тому конфлікт розв'язуємо через Інтерфейс.super
    @Override
    public String describe() {
        return Printable.super.describe() + " і " + Exportable.super.describe();
    }
}

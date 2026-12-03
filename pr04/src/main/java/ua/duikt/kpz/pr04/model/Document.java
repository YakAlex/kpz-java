package ua.duikt.kpz.pr04.model;

/** Абстрактний клас (дослід 1): спільні дані й поведінка документів. Створити його напряму не можна. */
public abstract class Document {

    private final String title;
    private final String author;

    protected Document(String title, String author) {
        this.title = title;
        this.author = author;
    }

    /** Абстрактний метод: кожен вид документа формує свій зміст. */
    public abstract String body();

    /** Звичайний метод: однаковий для всіх документів. */
    public String header() {
        return "«" + title + "», автор: " + author;
    }

    public String getTitle() {
        return title;
    }
}

package ua.duikt.kpz.pr04.model;

/** Лист: похідний від Document, реалізує лише Printable. */
public class Letter extends Document implements Printable {

    private final String recipient;

    public Letter(String title, String author, String recipient) {
        super(title, author);
        this.recipient = recipient;
    }

    @Override
    public String body() {
        return "лист для " + recipient;
    }

    @Override
    public void print() {
        System.out.println("  [друк] " + header() + " — " + body());
    }
}

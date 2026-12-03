package ua.duikt.kpz.pr04.model;

/** Дослід 2: клас реалізує обидва інтерфейси з однаковим default describe() і НЕ розв'язує конфлікт. */
public class DefaultConflictDocument extends Document implements Printable, Exportable {
    public DefaultConflictDocument(String title, String author) {
        super(title, author);
    }

    @Override public String body() { return "документ"; }
    @Override public void print() { System.out.println(header()); }
    @Override public String export(String format) { return getTitle() + "." + format; }
}

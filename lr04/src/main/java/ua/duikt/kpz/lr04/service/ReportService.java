package ua.duikt.kpz.lr04.service;

import ua.duikt.kpz.lr04.data.DataSource;
import ua.duikt.kpz.lr04.format.ReportFormatter;

// Сервіс знає лише інтерфейси, обидві залежності приходять через конструктор
public class ReportService {

    private final ReportFormatter formatter;
    private final DataSource source;

    public ReportService(ReportFormatter formatter, DataSource source) {
        this.formatter = formatter;
        this.source = source;
    }

    public String generate() {
        return formatter.format(source.load());
    }

    public String describe() {
        return "формат: " + formatter.name() + ", джерело: " + source.name();
    }

    protected DataSource source() {
        return source;
    }
}

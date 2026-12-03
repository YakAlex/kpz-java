package ua.duikt.kpz.lr04.app;

import ua.duikt.kpz.lr04.data.DataSource;
import ua.duikt.kpz.lr04.data.GradesDataSource;
import ua.duikt.kpz.lr04.data.SalesDataSource;
import ua.duikt.kpz.lr04.format.CsvFormatter;
import ua.duikt.kpz.lr04.format.HtmlFormatter;
import ua.duikt.kpz.lr04.format.MarkdownFormatter;
import ua.duikt.kpz.lr04.format.TextFormatter;
import ua.duikt.kpz.lr04.service.PagedReportService;
import ua.duikt.kpz.lr04.service.ReportService;

/** Точка збирання: тут і лише тут створюються всі об'єкти та з'єднуються між собою. */
public class Main {

    public static void main(String[] args) {
        DataSource grades = new GradesDataSource();
        DataSource sales = new SalesDataSource();

        run("Конфігурація 1", new ReportService(new TextFormatter(), grades));
        run("Конфігурація 2 (замінено лише формат)", new ReportService(new CsvFormatter(), grades));
        run("Конфігурація 3 (замінено лише джерело)", new ReportService(new CsvFormatter(), sales));
        run("Конфігурація 4", new ReportService(new HtmlFormatter(), sales));

        PagedReportService paged = new PagedReportService(new TextFormatter(), sales);
        System.out.println("=== Конфігурація 5 (розбиття на сторінки): " + paged.describe() + " ===");
        for (String page : paged.generatePages(3)) {
            System.out.println(page);
        }

        // Новий формат: лише новий клас MarkdownFormatter і цей рядок у точці збирання.
        run("Конфігурація 6 (новий формат)", new ReportService(new MarkdownFormatter(), grades));
        PagedReportService pagedMd = new PagedReportService(new MarkdownFormatter(), grades);
        System.out.println("=== Конфігурація 7 (Markdown по 3 рядки): " + pagedMd.describe() + " ===");
        for (String page : pagedMd.generatePages(3)) {
            System.out.println(page);
        }
    }

    private static void run(String label, ReportService service) {
        System.out.println("=== " + label + ": " + service.describe() + " ===");
        System.out.println(service.generate());
    }
}

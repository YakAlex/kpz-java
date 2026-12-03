package ua.duikt.kpz.pr04.app;

import ua.duikt.kpz.pr04.model.Document;
import ua.duikt.kpz.pr04.model.Exportable;
import ua.duikt.kpz.pr04.model.Letter;
import ua.duikt.kpz.pr04.model.Printable;
import ua.duikt.kpz.pr04.model.Report;
import ua.duikt.kpz.pr04.notify.EmailNotifier;
import ua.duikt.kpz.pr04.notify.SmsNotifier;
import ua.duikt.kpz.pr04.service.DocumentService;
import ua.duikt.kpz.pr04.service.TightDocumentService;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Дослід 1. Абстрактний клас ===");
        // Document d = new Document("x", "y");   // НЕ компілюється — див. compile-errors/AbstractProbe.java
        Document report = new Report("Звіт з практики", "Якименко О.", 12);
        Document letter = new Letter("Запрошення", "Деканат", "студентів ТЦР-31");
        System.out.println("report.header(): " + report.header() + " | body(): " + report.body());
        System.out.println("letter.header(): " + letter.header() + " | body(): " + letter.body());

        System.out.println();
        System.out.println("=== Дослід 2. Один об'єкт через посилання двох інтерфейсів ===");
        Report r = (Report) report;
        Printable p = r;
        Exportable e = r;
        p.print();                                         // через Printable доступний print()
        System.out.println("  e.export(\"PDF\") -> " + e.export("PDF"));   // через Exportable — export()
        // p.export("PDF");  e.print();                    // НЕ компілюються — див. compile-errors/InterfaceRefsProbe.java
        System.out.println("  p.describe() -> " + p.describe());
        System.out.println("  e.describe() -> " + e.describe());
        System.out.println("  Letter як Printable: " + ((Printable) letter).describe());

        System.out.println();
        System.out.println("=== Дослід 3. Залежність сервісу ===");
        System.out.println("TightDocumentService (сам створює EmailNotifier):");
        new TightDocumentService().publish(report, "student");

        System.out.println("DocumentService(new EmailNotifier()):");
        new DocumentService(new EmailNotifier()).publish(report, "student");
        System.out.println("DocumentService(new SmsNotifier()):");
        new DocumentService(new SmsNotifier()).publish(report, "+380501234567");
    }
}

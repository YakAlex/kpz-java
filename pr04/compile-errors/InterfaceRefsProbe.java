package ua.duikt.kpz.pr04.app;

import ua.duikt.kpz.pr04.model.Exportable;
import ua.duikt.kpz.pr04.model.Printable;
import ua.duikt.kpz.pr04.model.Report;

/** Дослід 2: через посилання інтерфейсу доступні лише методи цього інтерфейсу. */
public class InterfaceRefsProbe {
    void probe() {
        Report r = new Report("Звіт", "Якименко О.", 3);
        Printable p = r;
        Exportable e = r;
        p.export("PDF");
        e.print();
    }
}

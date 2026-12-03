package ua.duikt.kpz.lr04.data;

import java.util.List;

/** Джерело даних: успішність групи з дисципліни. */
public class GradesDataSource implements DataSource {

    @Override
    public String name() {
        return "успішність групи";
    }

    @Override
    public ReportData load() {
        return new ReportData("Успішність ТЦР-31, КПЗ Java",
                List.of("ПІБ", "ЛР", "ПР", "Разом"),
                List.of(
                        List.of("Бондар Олег", "28", "16", "44"),
                        List.of("Коваленко Андрій", "30", "18", "48"),
                        List.of("Ткаченко Ірина", "22", "14", "36"),
                        List.of("Шевчук Марина", "32", "18", "50"),
                        List.of("Мельник Сергій", "25", "12", "37")));
    }
}

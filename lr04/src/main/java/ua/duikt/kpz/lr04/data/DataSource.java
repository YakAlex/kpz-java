package ua.duikt.kpz.lr04.data;

/** Друга залежність сервісу: звідки беруться дані звіту. */
public interface DataSource {

    String name();

    ReportData load();
}

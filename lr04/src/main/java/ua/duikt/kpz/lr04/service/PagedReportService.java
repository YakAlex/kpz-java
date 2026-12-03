package ua.duikt.kpz.lr04.service;

import ua.duikt.kpz.lr04.data.DataSource;
import ua.duikt.kpz.lr04.format.Paginated;

import java.util.List;

// Приймає лише Paginated, тому CSV сюди передати не можна
public class PagedReportService extends ReportService {

    private final Paginated formatter;

    public PagedReportService(Paginated formatter, DataSource source) {
        super(formatter, source);
        this.formatter = formatter;
    }

    public List<String> generatePages(int rowsPerPage) {
        return formatter.formatPages(source().load(), rowsPerPage);
    }
}

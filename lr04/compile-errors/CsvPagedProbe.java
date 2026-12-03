package ua.duikt.kpz.lr04.app;

import ua.duikt.kpz.lr04.data.SalesDataSource;
import ua.duikt.kpz.lr04.format.CsvFormatter;
import ua.duikt.kpz.lr04.service.PagedReportService;

/** CSV не має можливості розбиття на сторінки — компілятор не дає її використати. */
public class CsvPagedProbe {
    void probe() {
        new PagedReportService(new CsvFormatter(), new SalesDataSource());
        new CsvFormatter().formatPages(new SalesDataSource().load(), 3);
    }
}

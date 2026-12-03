package ua.duikt.kpz.lr04.format;

import ua.duikt.kpz.lr04.data.ReportData;

import java.util.ArrayList;
import java.util.List;

// Додаткова можливість - розбиття на сторінки (окремий інтерфейс, ISP)
public interface Paginated extends ReportFormatter {

    default List<String> formatPages(ReportData data, int rowsPerPage) {
        List<ReportData> parts = data.split(rowsPerPage);
        List<String> pages = new ArrayList<>();
        for (int i = 0; i < parts.size(); i++) {
            String title = data.title() + " — сторінка " + (i + 1) + " з " + parts.size();
            pages.add(format(parts.get(i).withTitle(title)));
        }
        return pages;
    }
}

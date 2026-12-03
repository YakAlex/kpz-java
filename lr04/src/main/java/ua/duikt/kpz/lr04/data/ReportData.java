package ua.duikt.kpz.lr04.data;

import java.util.ArrayList;
import java.util.List;

// Дані звіту: назва, заголовки стовпців і рядки
public record ReportData(String title, List<String> columns, List<List<String>> rows) {

    // найбільша ширина значення у стовпці (разом із заголовком)
    public int columnWidth(int column) {
        int width = columns.get(column).length();
        for (List<String> row : rows) {
            width = Math.max(width, row.get(column).length());
        }
        return width;
    }

    public ReportData withTitle(String newTitle) {
        return new ReportData(newTitle, columns, rows);
    }

    // ділить рядки на частини по rowsPerPage
    public List<ReportData> split(int rowsPerPage) {
        List<ReportData> pages = new ArrayList<>();
        for (int from = 0; from < rows.size(); from += rowsPerPage) {
            int to = Math.min(from + rowsPerPage, rows.size());
            pages.add(new ReportData(title, columns, rows.subList(from, to)));
        }
        return pages;
    }
}

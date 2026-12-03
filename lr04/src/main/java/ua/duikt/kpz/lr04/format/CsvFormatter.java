package ua.duikt.kpz.lr04.format;

import ua.duikt.kpz.lr04.data.ReportData;

import java.util.List;

// CSV не реалізує Paginated: для CSV сторінки не мають сенсу
public class CsvFormatter extends AbstractTableFormatter {

    @Override
    public String name() {
        return "CSV";
    }

    @Override
    protected void writeStart(ReportData data, StringBuilder out) {
        // у CSV немає заголовка документа
    }

    @Override
    protected void writeRow(ReportData data, List<String> cells, boolean header, StringBuilder out) {
        for (int i = 0; i < cells.size(); i++) {
            out.append(escape(cells.get(i)));
            out.append(i < cells.size() - 1 ? "," : "\n");
        }
    }

    // значення з комою або лапками беремо в лапки
    private static String escape(String value) {
        if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }
}

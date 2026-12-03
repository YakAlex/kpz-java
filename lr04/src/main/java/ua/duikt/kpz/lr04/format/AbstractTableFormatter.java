package ua.duikt.kpz.lr04.format;

import ua.duikt.kpz.lr04.data.ReportData;

import java.util.List;

// Спільний порядок побудови таблиці для всіх форматів: початок, заголовки, рядки, кінець
public abstract class AbstractTableFormatter implements ReportFormatter {

    @Override
    public final String format(ReportData data) {
        StringBuilder out = new StringBuilder();
        writeStart(data, out);
        writeRow(data, data.columns(), true, out);
        for (List<String> row : data.rows()) {
            writeRow(data, row, false, out);
        }
        writeEnd(data, out);
        return out.toString();
    }

    protected abstract void writeStart(ReportData data, StringBuilder out);

    protected abstract void writeRow(ReportData data, List<String> cells, boolean header, StringBuilder out);

    protected void writeEnd(ReportData data, StringBuilder out) {
    }

    protected static String summary(ReportData data) {
        return "Рядків: " + data.rows().size();
    }
}

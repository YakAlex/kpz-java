package ua.duikt.kpz.lr04.format;

import ua.duikt.kpz.lr04.data.ReportData;

import java.util.List;

/** Текстова таблиця з вирівняними стовпцями. Підтримує розбиття на сторінки. */
public class TextFormatter extends AbstractTableFormatter implements Paginated {

    @Override
    public String name() {
        return "текст";
    }

    @Override
    protected void writeStart(ReportData data, StringBuilder out) {
        out.append("== ").append(data.title()).append(" ==\n");
    }

    @Override
    protected void writeRow(ReportData data, List<String> cells, boolean header, StringBuilder out) {
        StringBuilder line = new StringBuilder();
        for (int i = 0; i < cells.size(); i++) {
            line.append(String.format("%-" + data.columnWidth(i) + "s", cells.get(i)));
            if (i < cells.size() - 1) {
                line.append(" | ");
            }
        }
        out.append(line).append('\n');
        if (header) {
            out.append("-".repeat(line.length())).append('\n');
        }
    }

    @Override
    protected void writeEnd(ReportData data, StringBuilder out) {
        out.append(summary(data)).append('\n');
    }
}

package ua.duikt.kpz.lr04.format;

import ua.duikt.kpz.lr04.data.ReportData;

import java.util.List;

// Новий формат: доданий без жодних змін у ReportService
public class MarkdownFormatter extends AbstractTableFormatter implements Paginated {

    @Override
    public String name() {
        return "Markdown";
    }

    @Override
    protected void writeStart(ReportData data, StringBuilder out) {
        out.append("## ").append(data.title()).append("\n\n");
    }

    @Override
    protected void writeRow(ReportData data, List<String> cells, boolean header, StringBuilder out) {
        out.append("| ");
        for (String cell : cells) {
            out.append(cell.replace("|", "\\|")).append(" | ");
        }
        out.setLength(out.length() - 1);
        out.append('\n');
        if (header) {
            out.append("|").append("---|".repeat(cells.size())).append('\n');
        }
    }

    @Override
    protected void writeEnd(ReportData data, StringBuilder out) {
        out.append('\n').append(summary(data)).append('\n');
    }
}

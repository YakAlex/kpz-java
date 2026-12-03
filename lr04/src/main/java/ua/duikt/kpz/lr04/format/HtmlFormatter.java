package ua.duikt.kpz.lr04.format;

import ua.duikt.kpz.lr04.data.ReportData;

import java.util.List;

/** HTML-таблиця з екрануванням спецсимволів. Підтримує розбиття на сторінки. */
public class HtmlFormatter extends AbstractTableFormatter implements Paginated {

    @Override
    public String name() {
        return "HTML";
    }

    @Override
    protected void writeStart(ReportData data, StringBuilder out) {
        out.append("<h2>").append(escape(data.title())).append("</h2>\n<table>\n");
    }

    @Override
    protected void writeRow(ReportData data, List<String> cells, boolean header, StringBuilder out) {
        String tag = header ? "th" : "td";
        out.append("  <tr>");
        for (String cell : cells) {
            out.append('<').append(tag).append('>').append(escape(cell)).append("</").append(tag).append('>');
        }
        out.append("</tr>\n");
    }

    @Override
    protected void writeEnd(ReportData data, StringBuilder out) {
        out.append("</table>\n<p>").append(summary(data)).append("</p>\n");
    }

    private static String escape(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }
}

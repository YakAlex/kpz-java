package ua.duikt.kpz.lr04.format;

import ua.duikt.kpz.lr04.data.ReportData;

/** Абстракція формату звіту: саме від неї залежить ReportService. */
public interface ReportFormatter {

    String name();

    String format(ReportData data);
}

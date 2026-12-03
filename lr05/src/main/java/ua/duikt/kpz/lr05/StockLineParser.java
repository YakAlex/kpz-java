package ua.duikt.kpz.lr05;

import java.math.BigDecimal;

// Розбір рядка «артикул;кількість;ціна» - дані перевіряються тут
public class StockLineParser {

    private static final int FIELDS = 3;

    public static StockItem parse(String line, int lineNumber) throws InvalidRecordException {
        if (line.isBlank()) {
            throw new InvalidRecordException(lineNumber, "порожній рядок");
        }
        String[] parts = line.split(";", -1);
        if (parts.length != FIELDS) {
            throw new InvalidRecordException(lineNumber,
                    "очікувалось " + FIELDS + " поля, отримано " + parts.length);
        }
        String sku = parts[0].strip();
        int quantity = parseQuantity(parts[1].strip(), lineNumber);
        BigDecimal price = parsePrice(parts[2].strip(), lineNumber);
        try {
            return new StockItem(sku, quantity, price);
        } catch (IllegalArgumentException e) {
            // повідомлення вже зрозуміле, а сам виняток зберігаємо як причину
            InvalidRecordException invalid = new InvalidRecordException(lineNumber, e.getMessage());
            invalid.initCause(e);
            throw invalid;
        }
    }

    private static int parseQuantity(String raw, int lineNumber) throws InvalidRecordException {
        try {
            return Integer.parseInt(raw);
        } catch (NumberFormatException e) {
            throw new InvalidRecordException(lineNumber, "кількість \"" + raw + "\" не є цілим числом", e);
        }
    }

    private static BigDecimal parsePrice(String raw, int lineNumber) throws InvalidRecordException {
        try {
            return new BigDecimal(raw);
        } catch (NumberFormatException e) {
            throw new InvalidRecordException(lineNumber,
                    "ціна \"" + raw + "\" не є числом (дробова частина відділяється крапкою)", e);
        }
    }
}

package ua.duikt.kpz.lr05;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Підсумок імпорту: самі записи не зберігаються, лише кількість, сума і відхилені рядки
public class ImportResult {

    private final String source;
    private int imported;
    private BigDecimal totalValue = BigDecimal.ZERO;
    private final List<String> rejected = new ArrayList<>();

    ImportResult(String source) {
        this.source = source;
    }

    void accept(StockItem item) {
        imported++;
        totalValue = totalValue.add(item.value());
    }

    void reject(InvalidRecordException e) {
        rejected.add(e.getMessage());
    }

    public String source() {
        return source;
    }

    public int imported() {
        return imported;
    }

    public int rejectedCount() {
        return rejected.size();
    }

    public List<String> rejected() {
        return Collections.unmodifiableList(rejected);
    }

    public BigDecimal totalValue() {
        return totalValue.setScale(2, RoundingMode.HALF_UP);
    }
}

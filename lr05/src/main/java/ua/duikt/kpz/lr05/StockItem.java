package ua.duikt.kpz.lr05;

import java.math.BigDecimal;

// Позиція складу (варіант 2). Конструктор перевіряє дані, тому некоректний об'єкт не створиться
public record StockItem(String sku, int quantity, BigDecimal price) {

    public StockItem {
        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("артикул не може бути порожнім");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("кількість " + quantity + " має бути більшою за 0");
        }
        if (price == null || price.signum() < 0) {
            throw new IllegalArgumentException("ціна " + price + " не може бути від'ємною");
        }
    }

    public BigDecimal value() {
        return price.multiply(BigDecimal.valueOf(quantity));
    }
}

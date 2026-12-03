package ua.duikt.kpz.lr01;

import java.util.Locale;

/** Конвертер температури (варіант 3: °C, °F, K). Працює в циклі до команди виходу. */
public class Main {

    private static final TemperatureUnit[] UNITS = TemperatureUnit.values();

    public static void main(String[] args) {
        ConsoleIO io = new ConsoleIO();
        io.println("=== Конвертер одиниць: температура ===");

        while (true) {
            io.println("");
            io.println("Одиниці: " + unitMenu() + "  0) Вихід");
            Integer from = io.readInt("З (номер одиниці, 0 - вихід): ", 0, UNITS.length);
            if (from == null || from == 0) {
                break;
            }
            Integer to = io.readInt("У (номер одиниці): ", 1, UNITS.length);
            if (to == null) {
                break;
            }
            TemperatureUnit fromUnit = UNITS[from - 1];
            TemperatureUnit toUnit = UNITS[to - 1];

            Double value = readPhysicalValue(io, fromUnit);
            if (value == null) {
                break;
            }
            double result = TemperatureConverter.convert(value, fromUnit, toUnit);
            io.println("-> " + format(value) + " " + fromUnit.symbol() + " = "
                    + format(result) + " " + toUnit.symbol());
        }
        io.println("Вихід. Дякуємо за використання!");
    }

    // повторює запит, поки температура нижча за абсолютний нуль
    private static Double readPhysicalValue(ConsoleIO io, TemperatureUnit unit) {
        while (true) {
            Double value = io.readDouble("Значення (" + unit.symbol() + "): ");
            if (value == null || TemperatureConverter.isPhysical(value, unit)) {
                return value;
            }
            io.println("Помилка: температура не може бути нижчою за абсолютний нуль ("
                    + format(unit.absoluteZero()) + " " + unit.symbol() + "). Спробуйте ще раз.");
        }
    }

    private static String unitMenu() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < UNITS.length; i++) {
            sb.append(i + 1).append(") ").append(UNITS[i].symbol())
              .append(" (").append(UNITS[i].title()).append(")  ");
        }
        return sb.toString().trim();
    }

    // 2 знаки після коми без зайвих нулів
    static String format(double v) {
        String s = String.format(Locale.ROOT, "%.2f", v);
        s = s.replaceAll("0+$", "").replaceAll("\\.$", "");
        return s.equals("-0") ? "0" : s;
    }
}

package ua.duikt.kpz.lr01;

/**
 * Одиниці температури. Кожна одиниця вміє переводити своє значення в кельвіни і назад,
 * тому конвертація між будь-якою парою одиниць іде через кельвін як базову одиницю.
 */
public enum TemperatureUnit {

    CELSIUS("°C", "градуси Цельсія") {
        @Override double toKelvin(double v)   { return v + 273.15; }
        @Override double fromKelvin(double k) { return k - 273.15; }
    },
    FAHRENHEIT("°F", "градуси Фаренгейта") {
        @Override double toKelvin(double v)   { return (v - 32) * 5 / 9 + 273.15; }
        @Override double fromKelvin(double k) { return (k - 273.15) * 9 / 5 + 32; }
    },
    KELVIN("K", "кельвіни") {
        @Override double toKelvin(double v)   { return v; }
        @Override double fromKelvin(double k) { return k; }
    };

    private final String symbol;
    private final String title;

    TemperatureUnit(String symbol, String title) {
        this.symbol = symbol;
        this.title = title;
    }

    abstract double toKelvin(double value);

    abstract double fromKelvin(double kelvin);

    /** Абсолютний нуль у цій одиниці: нижче фізично неможливе значення. */
    public double absoluteZero() {
        return fromKelvin(0);
    }

    public String symbol() {
        return symbol;
    }

    public String title() {
        return title;
    }
}

package ua.duikt.kpz.lr01;

// Конвертація через кельвін
public class TemperatureConverter {

    public static double convert(double value, TemperatureUnit from, TemperatureUnit to) {
        return to.fromKelvin(from.toKelvin(value));
    }

    public static boolean isPhysical(double value, TemperatureUnit unit) {
        return value >= unit.absoluteZero() - 1e-9;
    }
}

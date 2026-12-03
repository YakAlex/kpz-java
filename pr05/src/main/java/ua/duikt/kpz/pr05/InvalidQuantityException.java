package ua.duikt.kpz.pr05;

/**
 * Власний перевірюваний виняток варіанта 2: некоректна кількість товару на складі.
 * Два конструктори: лише з повідомленням і з повідомленням та причиною (cause).
 */
public class InvalidQuantityException extends Exception {

    public InvalidQuantityException(String message) {
        super(message);
    }

    public InvalidQuantityException(String message, Throwable cause) {
        super(message, cause);
    }
}

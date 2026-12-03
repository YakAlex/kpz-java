package ua.duikt.kpz.lr05;

// Помилка файлу (немає вхідного файлу, не вдалося записати звіт), причина зберігається в cause
public class ImportException extends Exception {

    public ImportException(String message, Throwable cause) {
        super(message, cause);
    }

    // повідомлення разом з причиною - для користувача, без стектрейсу
    public String fullMessage() {
        Throwable cause = getCause();
        return cause == null ? getMessage()
                : getMessage() + " (" + InvalidRecordException.describe(cause) + ")";
    }
}

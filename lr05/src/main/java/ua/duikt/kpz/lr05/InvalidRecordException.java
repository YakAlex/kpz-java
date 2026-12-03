package ua.duikt.kpz.lr05;

/** Пошкоджений рядок вхідного файлу: номер рядка, причина і (якщо є) низькорівнева причина. */
public class InvalidRecordException extends Exception {

    private final int lineNumber;

    public InvalidRecordException(int lineNumber, String reason) {
        super("Рядок " + lineNumber + ": " + reason);
        this.lineNumber = lineNumber;
    }

    public InvalidRecordException(int lineNumber, String reason, Throwable cause) {
        super("Рядок " + lineNumber + ": " + reason + " [" + describe(cause) + "]", cause);
        this.lineNumber = lineNumber;
    }

    public int getLineNumber() {
        return lineNumber;
    }

    static String describe(Throwable cause) {
        return cause.getClass().getSimpleName() + ": " + cause.getMessage();
    }
}

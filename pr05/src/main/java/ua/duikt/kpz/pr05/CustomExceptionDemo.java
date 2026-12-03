package ua.duikt.kpz.pr05;

/** Дослід 2: перекидання низькорівневого винятку у власний — без причини і з причиною. */
public class CustomExceptionDemo {

    /** Спосіб 1: new InvalidQuantityException(e.getMessage()) — причина губиться. */
    static int parseLosingCause(String raw) throws InvalidQuantityException {
        try {
            return Integer.parseInt(raw);
        } catch (NumberFormatException e) {
            throw new InvalidQuantityException(e.getMessage());
        }
    }

    /** Спосіб 2: new InvalidQuantityException("…", e) — причина зберігається в ланцюжку. */
    static int parseKeepingCause(String raw) throws InvalidQuantityException {
        try {
            int quantity = Integer.parseInt(raw);
            if (quantity < 0) {
                throw new InvalidQuantityException("кількість не може бути від'ємною: " + quantity);
            }
            return quantity;
        } catch (NumberFormatException e) {
            throw new InvalidQuantityException("Некоректна кількість товару: \"" + raw + "\"", e);
        }
    }

    public static void run() {
        System.out.println("--- коректне значення ---");
        try {
            System.out.println("  parseKeepingCause(\"12\") = " + parseKeepingCause("12"));
            parseKeepingCause("-3");
        } catch (InvalidQuantityException e) {
            System.out.println("  " + e);
        }

        System.out.println("--- спосіб 1: new InvalidQuantityException(e.getMessage()) ---");
        try {
            parseLosingCause("abc");
        } catch (InvalidQuantityException e) {
            e.printStackTrace(System.out);
        }

        System.out.println("--- спосіб 2: new InvalidQuantityException(\"...\", e) ---");
        try {
            parseKeepingCause("abc");
        } catch (InvalidQuantityException e) {
            e.printStackTrace(System.out);
        }
    }
}

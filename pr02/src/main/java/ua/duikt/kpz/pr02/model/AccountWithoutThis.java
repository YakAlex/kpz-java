package ua.duikt.kpz.pr02.model;

/** Дослід 3: конструктор, у якому прибрано this — параметри затіняють поля. */
public class AccountWithoutThis {

    String owner;
    String number;
    double balance;

    public AccountWithoutThis(String owner, String number, double balance) {
        // Без this ліва й права частина — це той самий ПАРАМЕТР, поле не змінюється.
        owner = owner;
        number = number;
        balance = balance;
    }

    @Override
    public String toString() {
        return "AccountWithoutThis{owner=" + owner + ", number=" + number + ", balance=" + balance + "}";
    }
}

package ua.duikt.kpz.pr02.app;

import ua.duikt.kpz.pr02.model.Account;
import ua.duikt.kpz.pr02.model.AccountWithoutThis;
import ua.duikt.kpz.pr02.model.SamePackageProbe;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Дослід 1. Рівні доступу ===");
        System.out.println("З класу SamePackageProbe (пакет model):");
        SamePackageProbe.probe();

        System.out.println("З класу Main (пакет app):");
        Account a = new Account("Іван", "UA-2002", 150.0);
        // System.out.println(a.balance);   // НЕ компілюється: balance has private access in Account
        // System.out.println(a.number);    // НЕ компілюється: number is not public in Account
        // System.out.println(a.owner);     // НЕ компілюється: owner has protected access in Account
        System.out.println("  public    a.currency = " + a.currency);
        System.out.println("  через public-гетер a.getBalance() = " + a.getBalance());

        System.out.println();
        System.out.println("=== Дослід 2. Три види конструкторів ===");
        System.out.println("new Account():");
        Account byDefault = new Account();
        System.out.println("new Account(\"Марія\", \"UA-3003\", 1000.0):");
        Account full = new Account("Марія", "UA-3003", 1000.0);
        System.out.println("new Account(\"Петро\", \"UA-4004\"):");
        Account shortForm = new Account("Петро", "UA-4004");
        System.out.println(byDefault);
        System.out.println(full);
        System.out.println(shortForm);

        System.out.println();
        System.out.println("=== Дослід 3. this у конструкторі ===");
        System.out.println("з this:  " + new Account("Олег", "UA-5005", 777.0));
        System.out.println("без this: " + new AccountWithoutThis("Олег", "UA-5005", 777.0));

        System.out.println();
        System.out.println("=== Дослід 4. static vs звичайне поле ===");
        System.out.println("Account.getCount() = " + Account.getCount() + " (статичне поле, спільне)");
        System.out.println("full.getOwner()      = " + full.getOwner() + " (поле екземпляра)");
        System.out.println("shortForm.getOwner() = " + shortForm.getOwner() + " (поле екземпляра)");
        new Account("Ще один", "UA-6006");
        System.out.println("після ще одного new: Account.getCount() = " + Account.getCount());

        System.out.println();
        System.out.println("=== Дослід 5. final ===");
        System.out.println("full.getId() = " + full.getId() + " (final-поле, задане в конструкторі)");
        full.deposit(250.0);
        // Спроби перезаписати final-поле і final-змінну — див. compile-errors/final/FinalProbe.java
    }
}

package ua.duikt.kpz.pr02.app;

import ua.duikt.kpz.pr02.model.Account;

/** Дослід 1 (без коментарів): усі чотири члени з класу іншого пакета app. */
public class OtherPackageAccess {
    void probe(Account a) {
        System.out.println(a.balance);   // private
        System.out.println(a.number);    // за замовчуванням
        System.out.println(a.owner);     // protected
        System.out.println(a.currency);  // public
    }
}

package ua.duikt.kpz.pr02.model;

/** Дослід 1 (без коментарів): усі чотири члени з класу того самого пакета model. */
public class SamePackageAccess {
    void probe(Account a) {
        System.out.println(a.balance);   // private
        System.out.println(a.number);    // за замовчуванням
        System.out.println(a.owner);     // protected
        System.out.println(a.currency);  // public
    }
}

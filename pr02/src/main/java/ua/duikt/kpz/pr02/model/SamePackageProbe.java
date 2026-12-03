package ua.duikt.kpz.pr02.model;

/** Дослід 1: звернення до членів Account з іншого класу ТОГО САМОГО пакета model. */
public class SamePackageProbe {

    public static void probe() {
        Account a = new Account("Олена", "UA-1001", 500.0);

        // System.out.println(a.balance);   // НЕ компілюється: balance has private access in Account
        System.out.println("  default   a.number   = " + a.number);    // компілюється: той самий пакет
        System.out.println("  protected a.owner    = " + a.owner);     // компілюється: той самий пакет
        System.out.println("  public    a.currency = " + a.currency);  // компілюється
    }
}

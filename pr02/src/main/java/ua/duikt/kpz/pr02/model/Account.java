package ua.duikt.kpz.pr02.model;

/** Клас-сутність варіанта 2: банківський рахунок (власник, номер, баланс). */
public class Account {

    // Дослід 1: чотири члени з різними рівнями доступу
    private double balance;          // лише всередині класу Account
    String number;                   // за замовчуванням: у межах пакета model
    protected String owner;          // пакет model + підкласи в інших пакетах
    public String currency = "UAH";  // звідусіль

    // Дослід 4: статичне поле спільне для всіх об'єктів, звичайні поля — свої в кожного
    private static int count = 0;

    // Дослід 5: final-поле задається лише один раз — у конструкторі
    private final int id;

    // Дослід 2: три види конструкторів
    /** Конструктор без параметрів: типові значення. */
    public Account() {
        this("Невідомий", "UA-0000", 0.0);
        System.out.println("  [Account()] створено рахунок з типовими значеннями");
    }

    /** Повний конструктор. this.поле = параметр розрізняє поле й однойменний параметр. */
    public Account(String owner, String number, double balance) {
        count++;
        this.id = count;
        this.owner = owner;
        this.number = number;
        this.balance = balance;
        System.out.println("  [Account(owner, number, balance)] id=" + id);
    }

    /** Скорочений конструктор: викликає повний через this(...), баланс = 0. */
    public Account(String owner, String number) {
        this(owner, number, 0.0);
        System.out.println("  [Account(owner, number)] делеговано через this(...)");
    }

    public static int getCount() {
        return count;
    }

    public int getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public String getNumber() {
        return number;
    }

    public String getOwner() {
        return owner;
    }

    public void deposit(double amount) {
        // final-локальна змінна: значення можна присвоїти лише один раз
        final double before = balance;
        balance += amount;
        System.out.println("  поповнення " + id + ": " + before + " -> " + balance);
    }

    @Override
    public String toString() {
        return "Account{id=" + id + ", owner='" + owner + "', number='" + number
                + "', balance=" + balance + ", currency=" + currency + "}";
    }
}

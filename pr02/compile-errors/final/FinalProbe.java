/** Дослід 5: спроби перезаписати final-поле та final-локальну змінну. */
public class FinalProbe {

    private final int id;          // final-поле задається лише в конструкторі

    public FinalProbe(int id) {
        this.id = id;              // перше (і єдине дозволене) присвоєння
    }

    void changeId() {
        id = 99;                   // спроба перезаписати final-поле
    }

    void deposit(double balance) {
        final double before = balance;
        before = 0;                // спроба перезаписати final-локальну змінну
    }
}

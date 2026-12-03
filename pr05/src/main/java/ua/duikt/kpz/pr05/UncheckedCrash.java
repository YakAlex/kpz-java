package ua.duikt.kpz.pr05;

/**
 * Дослід 1: неперевірювані винятки компілятор не перевіряє — код компілюється,
 * але завершується помилкою під час виконання.
 */
public class UncheckedCrash {

    public static void main(String[] args) {
        int[] stock = {12, 0, 7};
        System.out.println("Кількість позицій: " + stock.length);
        System.out.println("Четверта позиція: " + stock[3]);   // ArrayIndexOutOfBoundsException
        System.out.println("Цей рядок не буде виведено");
    }
}

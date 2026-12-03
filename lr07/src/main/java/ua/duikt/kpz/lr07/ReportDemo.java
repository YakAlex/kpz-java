package ua.duikt.kpz.lr07;

/** Два запуски звіту з IDE без налаштування аргументів: з наявним і з відсутнім ключем. */
public class ReportDemo {

    public static void main(String[] args) {
        String[][] runs = {
                {"files/v2_issues.txt", "SHOP-286"},
                {"files/v2_issues.txt", "SHOP-000"},
        };
        for (String[] run : runs) {
            System.out.println("> java -jar report.jar " + run[0] + " " + run[1]);
            Main.run(run);
            System.out.println();
        }
    }
}

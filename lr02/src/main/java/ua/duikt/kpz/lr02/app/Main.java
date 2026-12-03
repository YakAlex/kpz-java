package ua.duikt.kpz.lr02.app;

import ua.duikt.kpz.lr02.domain.Group;
import ua.duikt.kpz.lr02.domain.Student;

import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        Group group = new Group("ТЦР-31");
        group.add(new Student("Коваленко Андрій", "ЗК-2301", 92));
        group.add(new Student("Шевчук Марина", "ЗК-2302", 78));
        group.add(new Student("Бондар Олег", 85));            // скорочений конструктор
        group.add(new Student("Ткаченко Ірина", 64));
        print(group);

        System.out.println();
        System.out.println("=== Спроби порушити стан ззовні ===");

        // 1. Змінити внутрішній список напряму
        List<Student> view = group.getStudents();
        try {
            view.add(new Student("Зайвий Студент", 100));
        } catch (UnsupportedOperationException e) {
            System.out.println("1) getStudents().add(...) -> відхилено (UnsupportedOperationException)");
        }
        try {
            view.clear();
        } catch (UnsupportedOperationException e) {
            System.out.println("2) getStudents().clear() -> відхилено (UnsupportedOperationException)");
        }
        System.out.printf(Locale.ROOT, "   склад: %d студентів, середній бал: %.2f%n", group.size(), group.averageGrade());

        // 2. Некоректні дані елемента
        try {
            group.add(new Student("Мельник Сергій", 105));
        } catch (IllegalArgumentException e) {
            System.out.println("3) new Student(..., 105) -> відхилено: " + e.getMessage());
        }
        try {
            group.add(new Student("   ", 70));
        } catch (IllegalArgumentException e) {
            System.out.println("4) new Student(\"   \", 70) -> відхилено: " + e.getMessage());
        }

        // 3. Некоректна зміна оцінки — стан не змінюється
        Student marina = group.getStudents().get(1);
        try {
            marina.setGrade(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("5) setGrade(-5) -> відхилено: " + e.getMessage()
                    + "; оцінка лишилась " + marina.getGrade());
        }

        // 4. Студент не може належати двом групам; null не додається
        Group other = new Group("ТЦР-32");
        System.out.println("6) додати студента з ТЦР-31 у ТЦР-32 -> " + (other.add(marina) ? "додано" : "відхилено"));
        System.out.println("7) додати null -> " + (group.add(null) ? "додано" : "відхилено"));
        System.out.printf(Locale.ROOT, "   склад: %d студентів, середній бал: %.2f%n", group.size(), group.averageGrade());

        System.out.println();
        System.out.println("=== Контрольовані зміни через методи агрегата ===");
        marina.setGrade(96);
        System.out.println("setGrade(96) для " + marina.getFullName());
        group.remove(4);
        System.out.println("remove(4) — відраховано студента #4");
        print(group);
        System.out.println("додати #2 у ТЦР-32 після змін -> "
                + (other.add(marina) ? "додано" : "відхилено: студент досі в групі " + marina.getGroup().getName()));
    }

    private static void print(Group group) {
        System.out.println("Група " + group.getName() + ":");
        for (Student s : group.getStudents()) {
            System.out.println("  + " + s);
        }
        System.out.printf(Locale.ROOT, "Середній бал: %.2f%n", group.averageGrade());
    }
}

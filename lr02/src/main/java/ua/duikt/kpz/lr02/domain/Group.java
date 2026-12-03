package ua.duikt.kpz.lr02.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Навчальна група. Середній бал не зберігається в полі, а рахується зі списку студентів
public final class Group {

    private final String name;
    private final List<Student> students = new ArrayList<>();

    public Group(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("назва групи не може бути порожньою");
        }
        this.name = name.strip();
    }

    public String getName() {
        return name;
    }

    // false - якщо студент null або вже є в якійсь групі
    public boolean add(Student student) {
        if (student == null || student.getGroup() != null) {
            return false;
        }
        students.add(student);
        student.attachTo(this);
        return true;
    }

    public boolean remove(int studentId) {
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            if (s.getId() == studentId) {
                students.remove(i);
                s.detach();
                return true;
            }
        }
        return false;
    }

    // список лише для читання
    public List<Student> getStudents() {
        return Collections.unmodifiableList(students);
    }

    public int size() {
        return students.size();
    }

    public double averageGrade() {
        if (students.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (Student s : students) {
            sum += s.getGrade();
        }
        return (double) sum / students.size();
    }
}

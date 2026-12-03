package ua.duikt.kpz.lr02.app;

import ua.duikt.kpz.lr02.domain.Group;
import ua.duikt.kpz.lr02.domain.Student;

/** Навмисно хибний код: спроби обійти захист моделі з пакета app. */
public class AppMisuse {
    void misuse(Group group, Student s) {
        s.attachTo(group);          // службова операція узгодження
        s.grade = -10;              // пряма зміна оцінки
        s.id = 1;                   // зміна незмінного номера
        group.students.clear();     // пряма зміна внутрішнього списку
    }
}

package ua.duikt.kpz.pr08;

/** Перша залежність: довідник команди. Реалізації немає — у тестах це стаб. */
public interface TeamDirectory {

    // скільки SP уже є у виконавця в спринті
    int sprintLoad(String assignee);
}

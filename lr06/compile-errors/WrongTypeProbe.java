package ua.duikt.kpz.lr06.app;

import ua.duikt.kpz.lr06.repo.Repository;
import ua.duikt.kpz.lr06.tracker.Issue;
import ua.duikt.kpz.lr06.tracker.Member;

/** Сховище задач не прийме учасника: тип перевіряє компілятор. */
public class WrongTypeProbe {
    void probe() {
        Repository<String, Issue> issues = new Repository<>();
        issues.put(new Member("pixel66", "Петренко Богдан", 60));
        Member m = issues.find("SHOP-238");
    }
}

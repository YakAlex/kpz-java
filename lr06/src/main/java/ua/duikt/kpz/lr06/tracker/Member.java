package ua.duikt.kpz.lr06.tracker;

import ua.duikt.kpz.lr06.repo.Keyed;

/** Учасник команди: логін (ключ), ПІБ, кількість закритих задач. */
public record Member(String login, String fullName, int closedIssues) implements Keyed<String> {

    public Member {
        if (login == null || login.isBlank()) {
            throw new IllegalArgumentException("логін не може бути порожнім");
        }
        if (closedIssues < 0) {
            throw new IllegalArgumentException("кількість закритих задач не може бути від'ємною");
        }
    }

    @Override
    public String key() {
        return login;
    }

    @Override
    public String toString() {
        return String.format("%-11s %3d закрито  %s", login, closedIssues, fullName);
    }
}

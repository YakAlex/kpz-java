package ua.duikt.kpz.lr06.tracker;

import ua.duikt.kpz.lr06.repo.Keyed;

/** Задача трекера: ключ, назва, оцінка у story points. */
public record Issue(String key, String title, int storyPoints) implements Keyed<String> {

    public Issue {
        if (key == null || key.isBlank()) {
            throw new IllegalArgumentException("ключ задачі не може бути порожнім");
        }
        if (storyPoints < 0) {
            throw new IllegalArgumentException("story points не можуть бути від'ємними");
        }
    }

    @Override
    public String toString() {
        return String.format("%-9s %3d SP  %s", key, storyPoints, title);
    }
}

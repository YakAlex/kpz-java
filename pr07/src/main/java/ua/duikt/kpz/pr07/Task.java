package ua.duikt.kpz.pr07;

/** Задача трекера (варіант 2): ключ, назва, story points. equals/hashCode тут не потрібні. */
public record Task(String key, String title, int storyPoints) {

    @Override
    public String toString() {
        return key + "(" + storyPoints + ")";
    }
}

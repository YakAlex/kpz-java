package ua.duikt.kpz.pr06;

import java.util.Objects;

// Задача (варіант 2). Ключ рівності - key; ключ змінюваний навмисно (дослід 3)
public class Issue {

    private String key;
    private final String title;
    private final int storyPoints;

    public Issue(String key, String title, int storyPoints) {
        this.key = key;
        this.title = title;
        this.storyPoints = storyPoints;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getTitle() {
        return title;
    }

    public int getStoryPoints() {
        return storyPoints;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Issue other)) {
            return false;
        }
        return Objects.equals(key, other.key);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(key);
    }

    @Override
    public String toString() {
        return key + " «" + title + "» " + storyPoints + " SP";
    }
}

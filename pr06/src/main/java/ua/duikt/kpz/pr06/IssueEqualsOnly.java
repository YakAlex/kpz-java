package ua.duikt.kpz.pr06;

import java.util.Objects;

/** Дослід 3, стан 2: перевизначено лише equals (за ключем), hashCode лишився з Object. */
public class IssueEqualsOnly {

    private final String key;
    private final String title;

    public IssueEqualsOnly(String key, String title) {
        this.key = key;
        this.title = title;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof IssueEqualsOnly other)) {
            return false;
        }
        return Objects.equals(key, other.key);
    }

    @Override
    public String toString() {
        return key + " «" + title + "»";
    }
}

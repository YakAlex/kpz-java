package ua.duikt.kpz.pr06;

/** Дослід 3, стан 1: ні equals, ні hashCode не перевизначено — успадковано з Object. */
public class IssueNoEquals {

    private final String key;
    private final String title;

    public IssueNoEquals(String key, String title) {
        this.key = key;
        this.title = title;
    }

    public String getKey() {
        return key;
    }

    @Override
    public String toString() {
        return key + " «" + title + "»";
    }
}

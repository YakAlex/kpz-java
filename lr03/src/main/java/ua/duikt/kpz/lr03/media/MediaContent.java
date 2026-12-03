package ua.duikt.kpz.lr03.media;

// Базовий тип медіаконтенту. Що має виконувати кожен різновид (LSP):
// тривалість >= 0, опис містить тип і назву, об'єкт після створення не змінюється
public abstract class MediaContent {

    private final String title;
    private final String author;
    private final int year;

    protected MediaContent(String title, String author, int year) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("назва не може бути порожньою");
        }
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("автор не може бути порожнім");
        }
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public abstract int durationSeconds();

    protected abstract String kind();

    protected String details() {
        return "";
    }

    // final - похідні класи не можуть змінити формат опису
    public final String describe() {
        String base = String.format("%s «%s» — %s, %d, тривалість %s",
                kind(), title, author, year, formatDuration(durationSeconds()));
        String extra = details();
        return extra.isEmpty() ? base : base + " (" + extra + ")";
    }

    public static String formatDuration(int seconds) {
        int h = seconds / 3600;
        int m = seconds % 3600 / 60;
        int s = seconds % 60;
        return h > 0 ? String.format("%d:%02d:%02d", h, m, s) : String.format("%d:%02d", m, s);
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }
}

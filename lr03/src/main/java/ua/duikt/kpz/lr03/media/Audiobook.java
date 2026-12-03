package ua.duikt.kpz.lr03.media;

/** Новий різновид, доданий без зміни коду обробки: аудіокнига з розділами. */
public class Audiobook extends MediaContent {

    private final int[] chapterMinutes;
    private final String narrator;

    public Audiobook(String title, String author, int year, int[] chapterMinutes, String narrator) {
        super(title, author, year);
        if (chapterMinutes == null || chapterMinutes.length == 0) {
            throw new IllegalArgumentException("аудіокнига має містити хоча б один розділ");
        }
        for (int m : chapterMinutes) {
            if (m <= 0) {
                throw new IllegalArgumentException("тривалість розділу має бути додатною");
            }
        }
        this.chapterMinutes = chapterMinutes.clone();   // захисна копія: об'єкт лишається незмінним
        this.narrator = narrator;
    }

    @Override
    public int durationSeconds() {
        int total = 0;
        for (int m : chapterMinutes) {
            total += m * 60;
        }
        return total;
    }

    @Override
    protected String kind() {
        return "Аудіокнига";
    }

    @Override
    protected String details() {
        return "розділів: " + chapterMinutes.length + ", читає " + narrator;
    }
}

package ua.duikt.kpz.lr03.media;

/** Фільм: тривалість задається хронометражем у хвилинах. */
public class Film extends MediaContent {

    private final int runtimeMinutes;
    private final String ageRating;

    public Film(String title, String director, int year, int runtimeMinutes, String ageRating) {
        super(title, director, year);
        if (runtimeMinutes <= 0) {
            throw new IllegalArgumentException("хронометраж має бути додатним");
        }
        this.runtimeMinutes = runtimeMinutes;
        this.ageRating = ageRating;
    }

    @Override
    public int durationSeconds() {
        return runtimeMinutes * 60;
    }

    @Override
    protected String kind() {
        return "Фільм";
    }

    @Override
    protected String details() {
        return "рейтинг " + ageRating;
    }
}

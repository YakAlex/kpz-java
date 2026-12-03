package ua.duikt.kpz.lr03.media;

/** Пісня: тривалість задається хвилинами й секундами треку. */
public class Song extends MediaContent {

    private final int minutes;
    private final int seconds;
    private final String album;

    public Song(String title, String artist, int year, int minutes, int seconds, String album) {
        super(title, artist, year);
        if (minutes < 0 || seconds < 0 || seconds > 59 || minutes * 60 + seconds == 0) {
            throw new IllegalArgumentException("некоректна тривалість треку");
        }
        this.minutes = minutes;
        this.seconds = seconds;
        this.album = album;
    }

    @Override
    public int durationSeconds() {
        return minutes * 60 + seconds;
    }

    @Override
    protected String kind() {
        return "Пісня";
    }

    @Override
    protected String details() {
        return album == null || album.isBlank() ? "" : "альбом «" + album + "»";
    }
}

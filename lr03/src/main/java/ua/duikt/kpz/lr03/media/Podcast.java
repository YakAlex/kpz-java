package ua.duikt.kpz.lr03.media;

/** Випуск подкасту: основна розмова плюс рекламні вставки по 30 секунд. */
public class Podcast extends MediaContent {

    public static final int AD_BREAK_SECONDS = 30;

    private final int episode;
    private final int talkMinutes;
    private final int adBreaks;

    public Podcast(String title, String host, int year, int episode, int talkMinutes, int adBreaks) {
        super(title, host, year);
        if (episode <= 0 || talkMinutes <= 0 || adBreaks < 0) {
            throw new IllegalArgumentException("некоректні дані випуску");
        }
        this.episode = episode;
        this.talkMinutes = talkMinutes;
        this.adBreaks = adBreaks;
    }

    @Override
    public int durationSeconds() {
        return talkMinutes * 60 + adBreaks * AD_BREAK_SECONDS;
    }

    @Override
    protected String kind() {
        return "Подкаст";
    }

    @Override
    protected String details() {
        return "випуск №" + episode + ", рекламних вставок: " + adBreaks;
    }
}

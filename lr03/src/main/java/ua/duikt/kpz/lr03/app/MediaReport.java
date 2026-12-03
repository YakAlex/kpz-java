package ua.duikt.kpz.lr03.app;

import ua.duikt.kpz.lr03.media.MediaContent;

// Обробляє масив через базовий тип, без instanceof - тому не змінюється при додаванні різновидів
public class MediaReport {

    public static void print(MediaContent[] library) {
        int total = 0;
        for (MediaContent item : library) {
            System.out.println("  " + item.describe());
            total += item.durationSeconds();
        }
        System.out.println("  Разом позицій: " + library.length + ", загальна тривалість "
                + MediaContent.formatDuration(total));
    }

    // перевірка контракту базового типу (LSP)
    public static boolean honoursContract(MediaContent item) {
        int d = item.durationSeconds();
        String text = item.describe();
        boolean stable = d == item.durationSeconds() && text.equals(item.describe());
        return d >= 0 && text.contains("«" + item.getTitle() + "»") && stable;
    }
}

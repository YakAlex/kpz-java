package ua.duikt.kpz.lr03.app;

import ua.duikt.kpz.lr03.media.Audiobook;
import ua.duikt.kpz.lr03.media.Film;
import ua.duikt.kpz.lr03.media.MediaContent;
import ua.duikt.kpz.lr03.media.Podcast;
import ua.duikt.kpz.lr03.media.Song;

public class Main {

    public static void main(String[] args) {
        MediaContent[] library = {
                new Film("Довбуш", "Олесь Санін", 2023, 125, "16+"),
                new Song("Стефанія", "Kalush Orchestra", 2022, 2, 58, "Stefania"),
                new Podcast("Розмови про IT", "Дмитро Ковальчук", 2024, 42, 51, 3),
                new Song("Обійми", "Океан Ельзи", 2013, 4, 25, "Земля"),
        };
        System.out.println("=== Медіатека: три різновиди ===");
        MediaReport.print(library);

        // Новий різновид додано окремим класом Audiobook; MediaReport.print не змінювався.
        MediaContent[] extended = {
                library[0], library[1], library[2], library[3],
                new Audiobook("Лісова пісня", "Леся Українка", 2021, new int[]{38, 41, 45}, "диктор студії"),
        };
        System.out.println();
        System.out.println("=== Медіатека після додавання різновиду Audiobook ===");
        MediaReport.print(extended);

        System.out.println();
        System.out.println("=== Перевірка контракту базового типу для кожного різновиду ===");
        for (MediaContent item : extended) {
            System.out.println("  " + item.getClass().getSimpleName() + ": "
                    + (MediaReport.honoursContract(item) ? "контракт виконано" : "ПОРУШЕННЯ"));
        }
    }
}

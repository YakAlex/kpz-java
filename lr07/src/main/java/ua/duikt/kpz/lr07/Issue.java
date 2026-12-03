package ua.duikt.kpz.lr07;

// Задача (варіант 2). equals у record порівнює всі поля - на цьому працює distinct()
public record Issue(String key, String status, String assignee, int storyPoints) {

    public Issue {
        if (key == null || key.isBlank() || status == null || status.isBlank()) {
            throw new IllegalArgumentException("ключ і статус не можуть бути порожніми");
        }
        if (storyPoints < 0) {
            throw new IllegalArgumentException("story points не можуть бути від'ємними: " + storyPoints);
        }
    }

    // рядок «ключ;статус;виконавець;story_points»
    public static Issue parse(String line) {
        String[] f = line.split(";", -1);
        if (f.length != 4) {
            throw new IllegalArgumentException("очікувалось 4 поля, отримано " + f.length + ": " + line);
        }
        return new Issue(f[0].strip(), f[1].strip(), f[2].strip(), Integer.parseInt(f[3].strip()));
    }

    public String describe() {
        return "статус " + status + ", виконавець " + assignee + ", " + storyPoints + " SP";
    }
}

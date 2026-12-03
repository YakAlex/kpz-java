package ua.duikt.kpz.pr08;

// Варіант 2: оцінка задачі від 1 до 13 SP, разом у спринті не більше 40 SP
public class Sprint {

    public static final int MIN_POINTS = 1;
    public static final int MAX_POINTS = 13;
    public static final int CAPACITY = 40;

    public boolean canAdd(int points, int current) {
        if (points < MIN_POINTS || points > MAX_POINTS) {
            throw new IllegalArgumentException(
                    "оцінка задачі " + points + " поза межами " + MIN_POINTS + ".." + MAX_POINTS);
        }
        if (current < 0 || current > CAPACITY) {
            throw new IllegalArgumentException("поточна сума спринту " + current + " поза межами 0.." + CAPACITY);
        }
        return current + points <= CAPACITY;
    }
}

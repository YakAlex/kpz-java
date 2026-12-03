package ua.duikt.kpz.pr08;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Дослід 2: межові значення варіанта 2 — оцінки 1 і 13, разом 40 і 41; поза межами — 0 і 14. */
class SprintBoundaryTest {

    private final Sprint sprint = new Sprint();

    @ParameterizedTest(name = "[{index}] canAdd(points={0}, current={1}) = {2}")
    @CsvSource({
            // points, current, expected
            "1,   0,  true",     // мінімальна оцінка
            "13,  0,  true",     // максимальна оцінка
            "13,  27, true",     // разом рівно 40 — ще можна
            "13,  28, false",    // разом 41 — вже ні
            "1,   39, true",     // разом рівно 40
            "1,   40, false"     // разом 41
    })
    void boundariesInsideRange(int points, int current, boolean expected) {
        assertEquals(expected, sprint.canAdd(points, current));
    }

    @ParameterizedTest(name = "[{index}] canAdd(points={0}) -> IllegalArgumentException")
    @ValueSource(ints = {0, 14})
    void estimateOutsideRangeIsRejected(int points) {
        assertThrows(IllegalArgumentException.class, () -> sprint.canAdd(points, 10));
    }
}

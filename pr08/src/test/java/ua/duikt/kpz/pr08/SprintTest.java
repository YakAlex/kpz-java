package ua.duikt.kpz.pr08;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Дослід 1: три тести за схемою Given-When-Then. */
class SprintTest {

    private Sprint sprint;

    @BeforeEach
    void setUp() {
        sprint = new Sprint();
    }

    @Test
    void givenSprintWithRoom_whenAddEightPoints_thenAllowed() {
        // Given: у спринті вже 30 SP
        int current = 30;
        // When: додаємо задачу на 8 SP (разом 38)
        boolean allowed = sprint.canAdd(8, current);
        // Then: задача вміщається
        assertTrue(allowed, "30 + 8 = 38 SP не перевищує ліміт 40");
    }

    @Test
    void givenEstimateAboveThirteen_whenCanAdd_thenIllegalArgument() {
        // Given / When / Then: оцінка 21 SP поза межами 1..13
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> sprint.canAdd(21, 10));
        assertEquals("оцінка задачі 21 поза межами 1..13", e.getMessage());
    }

    @Test
    void givenAlmostFullSprint_whenAddFivePoints_thenRejected() {
        // Given: у спринті вже 38 SP
        int current = 38;
        // When: додаємо задачу на 5 SP (разом 43)
        boolean allowed = sprint.canAdd(5, current);
        // Then: задача не вміщається
        assertFalse(allowed, "38 + 5 = 43 SP перевищує ліміт 40");
    }
}

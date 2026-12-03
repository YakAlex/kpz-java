package ua.duikt.kpz.pr08;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

/** Дослід 3: TeamDirectory — стаб (повертає дані), ChatNotifier — мок (перевіряємо виклик). */
@ExtendWith(MockitoExtension.class)
class IssueServiceTest {

    @Mock
    private TeamDirectory directory;      // стаб: when(...).thenReturn(...)

    @Mock
    private ChatNotifier notifier;        // мок: verify(...)

    @InjectMocks
    private IssueService service;         // створюється через конструктор з двома моками

    @Test
    void givenRoomInSprint_whenAssign_thenAssignedAndNotified() {
        // Given: у виконавця вже 27 SP
        when(directory.sprintLoad("olena")).thenReturn(27);
        // When: призначаємо задачу на 13 SP
        boolean assigned = service.assign("SHOP-238", 13, "olena");
        // Then: задачу призначено, і виконавець отримав рівно одне повідомлення
        assertTrue(assigned);
        verify(notifier).send("olena", "SHOP-238 (13 SP) призначено, у спринті 40 SP");
        verifyNoMoreInteractions(notifier);
    }

    @Test
    void givenFullSprint_whenAssign_thenRejectedAndNotified() {
        // Given: у виконавця вже 28 SP
        when(directory.sprintLoad("olena")).thenReturn(28);
        // When: задача на 13 SP дала б 41 SP
        boolean assigned = service.assign("SHOP-238", 13, "olena");
        // Then: задачу не призначено, але виконавця повідомлено про причину
        assertFalse(assigned);
        verify(notifier).send("olena", "SHOP-238 (13 SP) не вміщається: у спринті вже 28 з 40 SP");
    }
}

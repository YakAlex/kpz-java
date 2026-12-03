package ua.duikt.kpz.lr08;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ua.vendor.issues.IssueStatus;
import ua.vendor.issues.OverduePolicy;
import ua.vendor.issues.Vendor;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZoneOffset;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static ua.vendor.issues.IssueStatus.ESCALATE;
import static ua.vendor.issues.IssueStatus.ON_TRACK;
import static ua.vendor.issues.IssueStatus.OVERDUE;

// Приймальні тести OverduePolicy (варіант 2). Кожен тест має свій Clock.fixed,
// тому результат не залежить від дати, часового поясу і порядку запуску.
// Збірка: mvn test -Dbuild=N
class OverduePolicyAcceptanceTest {

    private static final ZoneId KYIV = ZoneId.of("Europe/Kyiv");
    private static final int BUILD = Integer.getInteger("build", 1);

    // Березень 2025: пн 03, вт 04, ср 05, чт 06, пт 07, сб 08, нд 09, пн 10
    private static final LocalDate MON_03 = LocalDate.of(2025, 3, 3);
    private static final LocalDate TUE_04 = LocalDate.of(2025, 3, 4);
    private static final LocalDate WED_05 = LocalDate.of(2025, 3, 5);
    private static final LocalDate THU_06 = LocalDate.of(2025, 3, 6);
    private static final LocalDate FRI_07 = LocalDate.of(2025, 3, 7);
    private static final LocalDate SAT_08 = LocalDate.of(2025, 3, 8);
    private static final LocalDate SUN_09 = LocalDate.of(2025, 3, 9);
    private static final LocalDate MON_10 = LocalDate.of(2025, 3, 10);

    // «сьогодні» для модуля - вказаний день, полудень за Києвом
    private static OverduePolicy policyOn(LocalDate today) {
        Clock clock = Clock.fixed(LocalDateTime.of(today, LocalTime.NOON).atZone(KYIV).toInstant(), KYIV);
        return Vendor.build(BUILD, clock);
    }

    // ---------- ON_TRACK ----------

    @Test
    @DisplayName("виконана задача з простроченим дедлайном — ON_TRACK")
    void doneIssueIsOnTrackEvenIfLate() {
        assertEquals(ON_TRACK, policyOn(WED_05).check(LocalDate.of(2025, 2, 3), true));
    }

    @Test
    @DisplayName("дедлайн сьогодні, не виконана — ON_TRACK")
    void deadlineTodayIsOnTrack() {
        assertEquals(ON_TRACK, policyOn(WED_05).check(WED_05, false));
    }

    @Test
    @DisplayName("дедлайн завтра — ON_TRACK")
    void deadlineInFutureIsOnTrack() {
        assertEquals(ON_TRACK, policyOn(WED_05).check(THU_06, false));
    }

    // ---------- робочі дні в будні ----------

    @Test
    @DisplayName("дедлайн учора (вт), сьогодні ср: 1 робочий день — OVERDUE")
    void oneWorkingDayIsOverdue() {
        assertEquals(OVERDUE, policyOn(WED_05).check(TUE_04, false));
    }

    @Test
    @DisplayName("дедлайн пн, сьогодні ср: 2 робочі дні — ESCALATE")
    void twoWorkingDaysEscalate() {
        assertEquals(ESCALATE, policyOn(WED_05).check(MON_03, false));
    }

    @Test
    @DisplayName("дедлайн місяць тому — ESCALATE")
    void longOverdueEscalates() {
        assertEquals(ESCALATE, policyOn(WED_05).check(LocalDate.of(2025, 2, 3), false));
    }

    // ---------- вихідні не рахуються ----------

    @Test
    @DisplayName("дедлайн пт, сьогодні пн: сб і нд не рахуються, 1 робочий день — OVERDUE")
    void weekendIsNotCountedFridayToMonday() {
        assertEquals(OVERDUE, policyOn(MON_10).check(FRI_07, false));
    }

    @Test
    @DisplayName("дедлайн чт, сьогодні пн: пт і пн — 2 робочі дні — ESCALATE")
    void thursdayToMondayEscalates() {
        assertEquals(ESCALATE, policyOn(MON_10).check(THU_06, false));
    }

    @Test
    @DisplayName("дедлайн пт, сьогодні нд: 0 робочих днів — OVERDUE")
    void onlyWeekendDaysAreOverdue() {
        assertEquals(OVERDUE, policyOn(SUN_09).check(FRI_07, false));
    }

    @Test
    @DisplayName("дедлайн сб, сьогодні пн: 1 робочий день (пн) — OVERDUE")
    void deadlineOnSaturdayCountsOnlyMonday() {
        assertEquals(OVERDUE, policyOn(MON_10).check(SAT_08, false));
    }

    // ---------- часовий пояс ----------

    @Test
    @DisplayName("годинник в UTC: 22:30 UTC 04.03 — це вже 00:30 05.03 за Києвом, дедлайн 04.03 — OVERDUE")
    void todayIsDeterminedByKyivTime() {
        Clock utcClock = Clock.fixed(LocalDateTime.of(2025, 3, 4, 22, 30).toInstant(ZoneOffset.UTC), ZoneOffset.UTC);
        OverduePolicy policy = Vendor.build(BUILD, utcClock);
        assertEquals(OVERDUE, policy.check(TUE_04, false));
    }

    // ---------- некоректні аргументи ----------

    @Test
    @DisplayName("дедлайн відсутній — IllegalArgumentException")
    void missingDeadlineIsRejected() {
        OverduePolicy policy = policyOn(WED_05);
        assertThrows(IllegalArgumentException.class, () -> policy.check(null, false));
    }
}

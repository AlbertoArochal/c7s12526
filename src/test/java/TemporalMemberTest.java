// File: TemporalMemberTest.java

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("TemporalMember")
class TemporalMemberTest {

    // --- Minimal concrete Training for tests (if ITraining requires methods, implement them here) ---
    static class TestTraining extends Training {
        public TestTraining(String date, int duration) {
            super(date, duration);
        }
        // Implement if your ITraining requires these; harmless otherwise:
        public int calculateBurnedCalories() { return 1; }
        public int calculateWelfarePoints() { return 2; }
        public String getDateAndTrainingType() { return getDate() + " TestTraining"; }
    }

    // --- Helpers (dates) ---
    private static LocalDate today()            { return LocalDate.now(); }
    private static LocalDate futureDays(int d)  { return LocalDate.now().plusDays(d); }
    private static LocalDate pastDays(int d)    { return LocalDate.now().minusDays(d); }

    // --- Helper (member factory) ---
    private static Member dummyMember() {
        return new Member(
                "Alice",            // name (non-empty)
                "Doe Smith",        // lastNames (non-empty)
                "ID-123",           // id (non-empty)
                170,                // height > 0
                65.0f               // weight > 0
        );
    }

    private static TemporalMember newTM(Member m, LocalDate start, LocalDate end) {
        return new TemporalMember(m, start, end);
    }

    private static Training newTraining(String date, int duration) {
        return new TestTraining(date, duration);
    }

    // --- Constructor tests ---
    @Nested
    @DisplayName("Constructor")
    class ConstructorTests {

        @Test
        void testConstructor_OK() {
            Member m = dummyMember();
            LocalDate start = pastDays(1);
            LocalDate end   = futureDays(10);

            TemporalMember tm = newTM(m, start, end);

            assertSame(m, tm.getMember());
            assertEquals(start, tm.getStartDate());
            assertEquals(end, tm.getEndDate());
        }

        @Test
        void testConstructor_StartAfterEndThrows() {
            Member m = dummyMember();
            LocalDate start = futureDays(5);
            LocalDate end   = futureDays(2); // invalid: start > end

            assertThrows(IllegalArgumentException.class, () -> newTM(m, start, end));
        }

        @Test
        void testConstructor_EndEqualsToday_OK() {
            // Validation only rejects end < today; end == today is allowed
            Member m = dummyMember();
            LocalDate start = pastDays(2);
            LocalDate end   = today();

            TemporalMember tm = newTM(m, start, end);
            assertEquals(end, tm.getEndDate());
        }

        @Test
        void testConstructor_StartEqualsEnd_OK_IfEndNotPast() {
            Member m = dummyMember();
            LocalDate t = futureDays(3); // same day for start and end; not in past
            TemporalMember tm = newTM(m, t, t);
            assertEquals(t, tm.getStartDate());
            assertEquals(t, tm.getEndDate());
        }
    }

    // --- Delegated getters to Member ---
    @Nested
    @DisplayName("Delegated getters")
    class DelegatedGetterTests {

        @Test
        void testGetName_OK() {
            Member m = dummyMember();
            TemporalMember tm = newTM(m, today(), futureDays(1));
            assertEquals(m.getName(), tm.getName());
        }

        @Test
        void testGetLastNames_OK() {
            Member m = dummyMember();
            TemporalMember tm = newTM(m, today(), futureDays(1));
            assertEquals(m.getLastNames(), tm.getLastNames());
        }

        @Test
        void testGetId_OK() {
            Member m = dummyMember();
            TemporalMember tm = newTM(m, today(), futureDays(1));
            assertEquals(m.getId(), tm.getId());
        }

        @Test
        void testGetHeight_OK() {
            Member m = dummyMember();
            TemporalMember tm = newTM(m, today(), futureDays(1));
            assertEquals(m.getHeight(), tm.getHeight());
        }

        @Test
        void testGetWeight_OK() {
            Member m = dummyMember();
            TemporalMember tm = newTM(m, today(), futureDays(1));
            assertEquals(m.getWeight(), tm.getWeight());
        }

        @Test
        void testToString_OK() {
            Member m = dummyMember();
            TemporalMember tm = newTM(m, today(), futureDays(1));
            String memberWithDates = String.format("%s,%s,%s", m.toString(), tm.getStartDate(), tm.getEndDate());
            assertEquals(memberWithDates, tm.toString());
        }
    }

    // --- progressToString delegation ---
    @Nested
    @DisplayName("progressToString")
    class ProgressToStringTests {

        @Test
        void testProgressToString_OK() {
            Member m = dummyMember();
            TemporalMember tm = newTM(m, pastDays(1), futureDays(10));

            String futureDate1 = futureDays(2).toString();
            String futureDate2 = futureDays(3).toString();

            String key1 = futureDate1 + " Yoga";
            String key2 = futureDate2 + " Cross";

            Training t1 = newTraining(futureDate1, 30);
            Training t2 = newTraining(futureDate2, 45);

            m.addTraining(key1, t1);
            m.addTraining(key2, t2);

            assertEquals(m.progressToString(), tm.progressToString());
            assertTrue(tm.progressToString().contains(m.getId()));
            assertTrue(tm.progressToString().contains(m.getId()));
        }

        @Test
        void testProgressToString_EmptyWhenMemberHasNoTrainings() {
            Member m = dummyMember();
            TemporalMember tm = newTM(m, pastDays(1), futureDays(10));
            assertEquals("", tm.progressToString());
        }
    }

    // --- Basic getters for dates & member reference (already present but kept) ---
    @Nested
    @DisplayName("Getters")
    class GetterTests {

        @Test
        void testGetters_ReturnStoredValues() {
            Member m = dummyMember();
            LocalDate start = today();
            LocalDate end   = futureDays(7);

            TemporalMember tm = newTM(m, start, end);

            assertSame(m, tm.getMember());
            assertEquals(start, tm.getStartDate());
            assertEquals(end, tm.getEndDate());
        }
    }

    // --- changeEndDate tests ---
    @Nested
    @DisplayName("changeEndDate")
    class ChangeEndDateTests {

        @Test
        void testChangeEndDate_OK() {
            Member m = dummyMember();
            TemporalMember tm = newTM(m, pastDays(1), futureDays(1));

            LocalDate newEnd = futureDays(30);
            tm.changeEndDate(newEnd);

            assertEquals(newEnd, tm.getEndDate());
        }

        @Test
        void testChangeEndDate_EndEqualsToday_OK() {
            Member m = dummyMember();
            TemporalMember tm = newTM(m, pastDays(3), futureDays(3));

            LocalDate t = today(); // allowed by validation
            tm.changeEndDate(t);

            assertEquals(t, tm.getEndDate());
        }
    }

    // --- isMemberVigente tests ---
    @Nested
    @DisplayName("isMemberVigente")
    class IsMemberVigenteTests {

        @Test
        void testIsMemberVigente_TrueWhenStartedAndNotEnded() {
            Member m = dummyMember();
            TemporalMember tm = newTM(m, pastDays(1), futureDays(5));
            assertTrue(tm.isMemberVigente());
        }

        @Test
        void testIsMemberVigente_FalseWhenStartInFuture() {
            Member m = dummyMember();
            TemporalMember tm = newTM(m, futureDays(1), futureDays(10));
            assertFalse(tm.isMemberVigente());
        }

        @Test
        void testIsMemberVigente_FalseWhenEndEqualsToday() {
            Member m = dummyMember();
            TemporalMember tm = newTM(m, pastDays(2), today());
            // vigente requires end > today; equals today => false
            assertFalse(tm.isMemberVigente());
        }

        @Test
        void testIsMemberVigente_TrueWhenStartEqualsTodayAndEndFuture() {
            Member m = dummyMember();
            TemporalMember tm = newTM(m, today(), futureDays(2));
            assertTrue(tm.isMemberVigente());
        }

        @Test
        void testIsMemberVigente_FalseWhenStartAndEndSameFutureDay() {
            Member m = dummyMember();
            LocalDate t = futureDays(4); // start == end in future
            TemporalMember tm = newTM(m, t, t);
            // start > today, so not vigente
            assertFalse(tm.isMemberVigente());
        }
    }
}

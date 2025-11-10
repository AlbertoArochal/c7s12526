// File: TrainingTest.java

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive tests for the Training abstract class.
 * We provide a stub ITraining and a concrete TestTraining for instantiation.
 */
class TrainingTest {

    /** Minimal stub so the class compiles during tests */
    interface ITraining {}

    /** Concrete subclass solely for testing instantiation of the abstract class */
    static class TestTraining extends Training implements ITraining {
        public TestTraining(String date, int duration) {
            super(date, duration);
        }
        public int calculateBurnedCalories() {return 1;}
        public int calculateWelfarePoints() {return 2;}
        public String getDateAndTrainingType() {return "TestTraining"; }
    }

    private static String futureDateTimeIso() {
        // Ensure it's safely in the future relative to any fast CI machine.
        return LocalDate.now().plusDays(2).toString();
    }

    @Nested
    @DisplayName("Constructor")
    class ConstructorTests {

        @Test
        @DisplayName("valid future ISO-8601 date + positive duration")
        void testConstructor_OK() {
            String date = futureDateTimeIso();
            int duration = 45;

            TestTraining t = new TestTraining(date, duration);

            assertEquals(date, t.getDate(), "date should be stored verbatim");
            assertEquals(duration, t.getDuration(), "duration should be stored");
            assertEquals(date + "," + duration, t.toString(), "toString should be 'date, duration'");
        }

        @Test
        @DisplayName("null date -> IllegalArgumentException")
        void testConstructor_NullDateThrows() {
            IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                    () -> new TestTraining(null, 30));
            assertTrue(ex.getMessage().contains("El format de la data no és vàlid"), "message should mention invalid date");
        }

        @Test
        @DisplayName("empty/blank date -> IllegalArgumentException")
        void testConstructor_BlankDateThrows() {
            IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                    () -> new TestTraining("   ", 30));
            assertTrue(ex.getMessage().contains("El format de la data no és vàlid"));
        }

        @Test
        @DisplayName("date in incorrect format -> IllegalArgumentException")
        void testConstructor_InvalidDateThrows() {
            IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                    () -> new TestTraining("20250912", 30));
            assertTrue(ex.getMessage().contains("El format de la data no és vàlid"));
        }

        @Test
        @DisplayName("duration = 0 -> IllegalArgumentException")
        void testConstructor_ZeroDurationThrows() {
            IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                    () -> new TestTraining(futureDateTimeIso(), 0));
            assertTrue(ex.getMessage().contains("La durada ha de ser positiva"));
        }

        @Test
        @DisplayName("duration < 0 -> IllegalArgumentException")
        void testConstructor_NegativeDurationThrows() {
            IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                    () -> new TestTraining(futureDateTimeIso(), -10));
            assertTrue(ex.getMessage().contains("La durada ha de ser positiva"));
        }
    }

    @Nested
    @DisplayName("Getters")
    class GetterTests {
        @Test
        @DisplayName("getDate() and getDuration() return stored values")
        void testGetDateGetDuration_OK() {
            String date = futureDateTimeIso();
            int duration = 60;
            TestTraining t = new TestTraining(date, duration);

            assertEquals(date, t.getDate());
            assertEquals(duration, t.getDuration());
        }
    }

    @Nested
    @DisplayName("setDate")
    class SetDateTests {

        @Test
        @DisplayName("setDate with valid future ISO-8601 date-time updates value")
        void testSetDate_OK() {
            TestTraining t = new TestTraining(futureDateTimeIso(), 30);
            String newDate = futureDateTimeIso(); // another future date
            t.setDate(newDate);
            assertEquals(newDate, t.getDate());
        }

        @Test
        @DisplayName("setDate with null -> IllegalArgumentException")
        void testSetDate_nullDateThrows() {
            TestTraining t = new TestTraining(futureDateTimeIso(), 30);
            IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                    () -> t.setDate(null));
            assertTrue(ex.getMessage().contains("El format de la data no és vàlid"));
        }

        @Test
        @DisplayName("setDate with blank -> IllegalArgumentException")
        void testSetDate_blankDateThrows() {
            TestTraining t = new TestTraining(futureDateTimeIso(), 30);
            IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                    () -> t.setDate("  "));
            assertTrue(ex.getMessage().contains("El format de la data no és vàlid"));
        }

        @Test
        @DisplayName("setDate with past date -> IllegalArgumentException")
        void testSetDate_invalidDateThrows() {
            TestTraining t = new TestTraining(futureDateTimeIso(), 30);
            IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                    () -> t.setDate("20240912"));
            assertTrue(ex.getMessage().contains("El format de la data no és vàlid"));
        }
    }

    @Nested
    @DisplayName("setDuration")
    class SetDurationTests {

        @Test
        @DisplayName("setDuration with positive value updates")
        void testSetDuration_OK() {
            TestTraining t = new TestTraining(futureDateTimeIso(), 10);
            t.setDuration(90);
            assertEquals(90, t.getDuration());
        }

        @Test
        @DisplayName("setDuration(0) -> IllegalArgumentException")
        void testSetDuration_zeroThrows() {
            TestTraining t = new TestTraining(futureDateTimeIso(), 10);
            IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                    () -> t.setDuration(0));
            assertTrue(ex.getMessage().contains("La durada ha de ser positiva"));
        }

        @Test
        @DisplayName("setDuration(negative) -> IllegalArgumentException")
        void testSetDuration_negativeThrows() {
            TestTraining t = new TestTraining(futureDateTimeIso(), 10);
            IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                    () -> t.setDuration(-5));
            assertTrue(ex.getMessage().contains("La durada ha de ser positiva"));
        }
    }

    @Nested
    @DisplayName("toString")
    class ToStringTests {

        @Test
        @DisplayName("returns 'date, duration'")
        void testToString_OK() {
            String date = futureDateTimeIso();
            int duration = 25;
            TestTraining t = new TestTraining(date, duration);
            assertEquals(date + "," + duration, t.toString());
        }
    }
}

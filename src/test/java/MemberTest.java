// File: MemberTest.java

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Member")
class MemberTest {

    // --- Minimal concrete Training for tests ---
    static class TestTraining extends Training {
        public TestTraining(String date, int duration) {
            super(date, duration);
        }
        public int calculateBurnedCalories() {return 1;}
        public int calculateWelfarePoints() {return 2;}
        public String getDateAndTrainingType() {return "2025-09-12 Yoga";}
    }

    // --- Helpers ---
    private static String futureDateIso(int days) { return LocalDate.now().plusDays(days).toString(); }

    private static Member newValidMember() {
        return new Member("Alice", "Doe Smith", "ID-123", 170, 65.0f);
    }

    private static Training newTraining(int daysAhead, int duration) {
        return new TestTraining(futureDateIso(daysAhead), duration);
    }

    // --------------------------
    // Constructor
    // --------------------------
    @Nested
    @DisplayName("Constructor")
    class ConstructorTests {

        @Test
        void testConstructor_OK() {
            Member m = new Member("Alice", "Doe Smith", "ID-123", 170, 65.0f);
            assertEquals("Alice", m.getName());
            assertEquals("Doe Smith", m.getLastNames());
            assertEquals("ID-123", m.getId());
            assertEquals(170, m.getHeight());
            assertEquals(65.0f, m.getWeight());
        }

        @Test
        void testConstructor_InvalidNameThrows() {
            assertThrows(IllegalArgumentException.class, () -> new Member(null, "LN", "ID", 170, 65.0f));
            assertThrows(IllegalArgumentException.class, () -> new Member("", "LN", "ID", 170, 65.0f));
        }

        @Test
        void testConstructor_InvalidLastNamesThrows() {
            assertThrows(IllegalArgumentException.class, () -> new Member("N", null, "ID", 170, 65.0f));
            assertThrows(IllegalArgumentException.class, () -> new Member("N", "", "ID", 170, 65.0f));
        }

        @Test
        void testConstructor_InvalidIdThrows() {
            assertThrows(IllegalArgumentException.class, () -> new Member("N", "LN", null, 170, 65.0f));
            assertThrows(IllegalArgumentException.class, () -> new Member("N", "LN", "", 170, 65.0f));
        }

        @Test
        void testConstructor_InvalidHeightThrows() {
            assertThrows(IllegalArgumentException.class, () -> new Member("N", "LN", "ID", 0, 65.0f));
            assertThrows(IllegalArgumentException.class, () -> new Member("N", "LN", "ID", -1, 65.0f));
        }

        @Test
        void testConstructor_InvalidWeightThrows() {
            assertThrows(IllegalArgumentException.class, () -> new Member("N", "LN", "ID", 170, 0f));
            assertThrows(IllegalArgumentException.class, () -> new Member("N", "LN", "ID", 170, -2f));
        }
    }

    // --------------------------
    // Getters
    // --------------------------
    @Nested
    @DisplayName("Getters")
    class GetterTests {
        @Test
        void testGetters_ReturnStoredValues() {
            Member m = newValidMember();
            assertEquals("Alice", m.getName());
            assertEquals("Doe Smith", m.getLastNames());
            assertEquals("ID-123", m.getId());
            assertEquals(170, m.getHeight());
            assertEquals(65.0f, m.getWeight());
        }
    }

    // --------------------------
    // hasTraining
    // --------------------------
    @Nested
    @DisplayName("hasTraining")
    class HasTrainingTests {

        @Test
        void testHasTraining_ThrowsOnNullOrEmpty() {
            Member m = newValidMember();
            assertThrows(IllegalArgumentException.class, () -> m.hasTraining(null));
            assertThrows(IllegalArgumentException.class, () -> m.hasTraining(""));
        }

        @Test
        void testHasTraining_FalseWhenMissing() {
            Member m = newValidMember();
            assertFalse(m.hasTraining("2026-01-05 Yoga"));
        }

        @Test
        void testHasTraining_TrueAfterAdd() {
            Member m = newValidMember();
            String key = futureDateIso(2) + " Yoga";
            m.addTraining(key, newTraining(2, 30));
            assertTrue(m.hasTraining(key));
        }
    }

    // --------------------------
    // addTraining
    // --------------------------
    @Nested
    @DisplayName("addTraining")
    class AddTrainingTests {

        @Test
        void testAddTraining_OK() {
            Member m = newValidMember();
            String key = futureDateIso(3) + " Cross";
            Training t = newTraining(3, 40);

            m.addTraining(key, t);
            assertSame(t, m.getTraining(key));
        }

        @Test
        void testAddTraining_ThrowsOnNullKeyOrEmpty() {
            Member m = newValidMember();
            Training t = newTraining(2, 25);
            assertThrows(IllegalArgumentException.class, () -> m.addTraining(null, t));
            assertThrows(IllegalArgumentException.class, () -> m.addTraining("", t));
        }

        @Test
        void testAddTraining_ThrowsOnNullTraining() {
            Member m = newValidMember();
            String key = futureDateIso(2) + " Yoga";
            assertThrows(IllegalArgumentException.class, () -> m.addTraining(key, null));
        }

        @Test
        void testAddTraining_ThrowsOnDuplicateKey() {
            Member m = newValidMember();
            String key = futureDateIso(4) + " Yoga";
            m.addTraining(key, newTraining(4, 20));
            assertThrows(IllegalArgumentException.class, () -> m.addTraining(key, newTraining(4, 25)));
        }
    }

    // --------------------------
    // getTraining
    // --------------------------
    @Nested
    @DisplayName("getTraining")
    class GetTrainingTests {

        @Test
        void testGetTraining_OK() {
            Member m = newValidMember();
            String key = futureDateIso(5) + " Yoga";
            Training t = newTraining(5, 50);
            m.addTraining(key, t);

            Training got = m.getTraining(key);
            assertSame(t, got);
        }

        @Test
        void testGetTraining_ThrowsOnNullOrEmptyKey() {
            Member m = newValidMember();
            assertThrows(IllegalArgumentException.class, () -> m.getTraining(null));
            assertThrows(IllegalArgumentException.class, () -> m.getTraining(""));
        }

        @Test
        void testGetTraining_ThrowsWhenNotFound() {
            Member m = newValidMember();
            assertThrows(IllegalArgumentException.class, () -> m.getTraining("2027-02-02 Yoga"));
        }
    }

    // --------------------------
    // updateTraining
    // --------------------------
    @Nested
    @DisplayName("updateTraining")
    class UpdateTrainingTests {

        @Test
        void testUpdateTraining_OK() {
            Member m = newValidMember();
            String key = futureDateIso(6) + " Cross";
            Training initial = newTraining(6, 30);
            Training updated = newTraining(7, 45); // date can differ; key controls the slot

            m.addTraining(key, initial);
            m.updateTraining(key, updated);

            assertSame(updated, m.getTraining(key));
        }

        @Test
        void testUpdateTraining_ThrowsOnNullOrEmptyKey() {
            Member m = newValidMember();
            Training t = newTraining(3, 30);
            assertThrows(IllegalArgumentException.class, () -> m.updateTraining(null, t));
            assertThrows(IllegalArgumentException.class, () -> m.updateTraining("", t));
        }

        @Test
        void testUpdateTraining_ThrowsOnNullTraining() {
            Member m = newValidMember();
            String key = futureDateIso(3) + " Yoga";
            m.addTraining(key, newTraining(3, 20));
            assertThrows(IllegalArgumentException.class, () -> m.updateTraining(key, null));
        }

        @Test
        void testUpdateTraining_ThrowsWhenNotFound() {
            Member m = newValidMember();
            String key = futureDateIso(8) + " Yoga";
            assertThrows(IllegalArgumentException.class, () -> m.updateTraining(key, newTraining(8, 35)));
        }
    }

    // --------------------------
    // String exports
    // --------------------------
    @Nested
    @DisplayName("String exports")
    class StringExportTests {

        @Test
        void testToString_FormatOK() {
            Member m = new Member("Bob", "Foo Bar", "ID-9", 180, 73.5f);
            String expected = String.join(",", "Bob", "Foo Bar", "ID-9", "180", "73.50");
            assertEquals(expected, m.toString());
        }

        @Test
        void testProgressToString_ContainsAllEntriesRegardlessOfOrder() {
            Member m = newValidMember();
            String key1 = futureDateIso(2) + " yoga";
            String key2 = futureDateIso(3) + " cross";

            Training t1 = newTraining(2, 20); // toString -> "<date1>, 20"
            Training t2 = newTraining(3, 45); // toString -> "<date2>, 45"

            m.addTraining(key1, t1);
            m.addTraining(key2, t2);

            String out = m.progressToString();
            // Expect two lines; order is unspecified (HashMap)
            String line1 = m.getId() + "," + t1.toString();
            String line2 = m.getId() + "," + t2.toString();

            // Quick order-agnostic assertions
            String[] lines = out.split("\\R");
            assertEquals(2, lines.length, "Should export two lines");
            assertTrue(out.contains(line1), "Output should contain yoga entry");
            assertTrue(out.contains(line2), "Output should contain Cross entry");
        }
    }
}

// File: MemberListTest.java

import org.junit.jupiter.api.*;

import java.util.List;
import java.util.Locale;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("MemberList")
public class MemberListTest {

    // --- Minimal concrete Training for tests (satisfies abstract methods) ---
    static class TestTraining extends Training {
        public TestTraining(String date, int duration) {
            super(date, duration);
        }
        @Override public int calculateBurnedCalories() { return 1; }
        @Override public int calculateWelfarePoints() { return 2; }
        @Override public String getDateAndTrainingType() { return getDate() + " TestTraining"; }
    }

    // --- Helpers ---
    private static String futureDateIso(int days) {
        return LocalDate.now().plusDays(days).toString(); // yyyy-MM-dd
    }
    private static Training newTraining(int daysAhead, int duration) {
        return new TestTraining(futureDateIso(daysAhead), duration);
    }
    private static Member newMember(String id, String lastNames, String name, int height, float weight) {
        return new Member(name, lastNames, id, height, weight);
    }
    private static TemporalMember newTemporalMember(String id, String lastNames, String name, int height, float weight,
                                                    int startOffsetDays, int endOffsetDays) {
        Member m = newMember(id, lastNames, name, height, weight);
        LocalDate start = LocalDate.now().plusDays(startOffsetDays);
        LocalDate end   = LocalDate.now().plusDays(endOffsetDays);
        return new TemporalMember(m, start, end);
    }

    @BeforeAll
    public static void setUpClass() {
        Locale.setDefault(Locale.US);
    }

    @AfterAll
    public static void tearDownClass() {
        // no-op
    }

    @BeforeEach
    public void setUp() {
        // no-op
    }

    @AfterEach
    public void tearDown() {
        // no-op
    }

    // -----------------------------------------
    // Constructor
    // -----------------------------------------
    @Nested
    @DisplayName("Constructor")
    class ConstructorTests {
        @Test
        void testConstructor_OK() {
            assertDoesNotThrow(TemporalMemberList::new);
        }
    }

    // -----------------------------------------
    // getMember
    // -----------------------------------------
    @Nested
    @DisplayName("getMember")
    class GetMemberTests {

        @Test
        void testGetMember_OK() {
            TemporalMember tm = newTemporalMember("12345", "Doe", "John", 132, 45.3f, -1, 10);
            TemporalMemberList memberList = new TemporalMemberList();
            memberList.addMember(tm);
            assertEquals(tm, memberList.getMember("12345"));
        }

        @Test
        void testGetMember_RaisesExceptionForNonexistingMember() {
            TemporalMember tm = newTemporalMember("12345", "Doe", "John", 132, 45.3f, -1, 10);
            TemporalMemberList memberList = new TemporalMemberList();
            memberList.addMember(tm);
            Exception exception = assertThrows(IllegalArgumentException.class,
                    () -> memberList.getMember("0000"));
            assertEquals("Soci no trobat", exception.getMessage());
        }

        @Test
        void testGetMember_RaisesExceptionForNullMemberId() {
            TemporalMember tm = newTemporalMember("12345", "Doe", "John", 132, 45.3f, -1, 10);
            TemporalMemberList memberList = new TemporalMemberList();
            memberList.addMember(tm);
            Exception exception = assertThrows(IllegalArgumentException.class,
                    () -> memberList.getMember(null));
            assertEquals("El DNI no pot ser null o buit", exception.getMessage());
        }

        @Test
        void testGetMember_RaisesExceptionForEmptyMemberId() {
            TemporalMember tm = newTemporalMember("12345", "Doe", "John", 132, 45.3f, -1, 10);
            TemporalMemberList memberList = new TemporalMemberList();
            memberList.addMember(tm);
            Exception exception = assertThrows(IllegalArgumentException.class,
                    () -> memberList.getMember(""));
            assertEquals("El DNI no pot ser null o buit", exception.getMessage());
        }
    }

    // -----------------------------------------
    // addMember
    // -----------------------------------------
    @Nested
    @DisplayName("addMember")
    class AddMemberTests {

        @Test
        void testAddMember_OK() {
            TemporalMember tm = newTemporalMember("12345", "Doe", "John", 132, 45.3f, -1, 10);
            TemporalMemberList memberList = new TemporalMemberList();
            assertDoesNotThrow(() -> memberList.addMember(tm));
        }

        @Test
        void testAddMember_RaisesExceptionForNullMember() {
            TemporalMemberList memberList = new TemporalMemberList();
            Exception exception = assertThrows(IllegalArgumentException.class,
                    () -> memberList.addMember(null));
            assertEquals("El soci no pot ser null", exception.getMessage());
        }

        @Test
        void testAddMember_RaisesExceptionForExistingMember() {
            TemporalMember tm = newTemporalMember("12345", "Doe", "John", 132, 45.3f, -1, 10);
            TemporalMemberList memberList = new TemporalMemberList();
            memberList.addMember(tm);
            Exception exception = assertThrows(IllegalArgumentException.class,
                    () -> memberList.addMember(tm));
            assertEquals("Soci amb aquest DNI ja existeix", exception.getMessage());
        }
    }

    // -----------------------------------------
    // filterByLastNames
    // -----------------------------------------
    @Nested
    @DisplayName("filterByLastNames")
    class FilterByLastNamesTests {

        @Test
        void testFilterByLastNames_OK() {
            TemporalMember tm1 = newTemporalMember("12345", "Doertz", "John", 132, 45.3f, -1, 10);
            TemporalMember tm2 = newTemporalMember("12346", "Doeng",  "Jane", 133, 50.0f, -2, 20);
            TemporalMember tm3 = newTemporalMember("12347", "Beam",   "Jim",  134, 55.5f, -3, 30);
            TemporalMemberList memberList = new TemporalMemberList();
            memberList.addMember(tm1);
            memberList.addMember(tm2);
            memberList.addMember(tm3);

            List<TemporalMember> result = memberList.filterByLastNames("Doe");
            assertEquals(2, result.size());
            assertTrue(result.contains(tm1));
            assertTrue(result.contains(tm2));
            assertFalse(result.contains(tm3));
        }

        @Test
        void testFilterByLastNames_EmptyInputReturnsFullList() {
            TemporalMember tm1 = newTemporalMember("12345", "Doertz", "John", 132, 45.3f, -1, 10);
            TemporalMember tm2 = newTemporalMember("12346", "Doeng",  "Jane", 133, 50.0f, -2, 20);
            TemporalMember tm3 = newTemporalMember("12347", "Beam",   "Jim",  134, 55.5f, -3, 30);
            TemporalMemberList memberList = new TemporalMemberList();
            memberList.addMember(tm1);
            memberList.addMember(tm2);
            memberList.addMember(tm3);

            List<TemporalMember> result = memberList.filterByLastNames("");
            assertEquals(3, result.size());
            assertTrue(result.contains(tm1));
            assertTrue(result.contains(tm2));
            assertTrue(result.contains(tm3));
        }

        @Test
        void testFilterByLastNames_RaisesExceptionForNullLastNames() {
            TemporalMemberList memberList = new TemporalMemberList();
            Exception exception = assertThrows(IllegalArgumentException.class,
                    () -> memberList.filterByLastNames(null));
            assertEquals("Els cognoms no poden ser null", exception.getMessage());
        }
    }

    // -----------------------------------------
    // filterByMinWeight
    // -----------------------------------------
    @Nested
    @DisplayName("filterByMinWeight")
    class FilterByMinWeightTests {

        @Test
        void testFilterByMinWeight_OK() {
            TemporalMember tm1 = newTemporalMember("12345", "Doertz", "John", 132, 45.3f, -1, 10);
            TemporalMember tm2 = newTemporalMember("12346", "Doeng",  "Jane", 133, 50.0f, -2, 20);
            TemporalMember tm3 = newTemporalMember("12347", "Beam",   "Jim",  134, 55.5f, -3, 30);
            TemporalMemberList memberList = new TemporalMemberList();
            memberList.addMember(tm1);
            memberList.addMember(tm2);
            memberList.addMember(tm3);

            List<TemporalMember> result = memberList.filterByMinWeight(50.0f);
            assertEquals(2, result.size());
            assertTrue(result.contains(tm2));
            assertTrue(result.contains(tm3));
            assertFalse(result.contains(tm1));
        }

        @Test
        void testFilterByMinWeight_EmptyInputReturnsFullList() {
            TemporalMember tm1 = newTemporalMember("12345", "Doertz", "John", 132, 45.3f, -1, 10);
            TemporalMember tm2 = newTemporalMember("12346", "Doeng",  "Jane", 133, 50.0f, -2, 20);
            TemporalMember tm3 = newTemporalMember("12347", "Beam",   "Jim",  134, 55.5f, -3, 30);
            TemporalMemberList memberList = new TemporalMemberList();
            memberList.addMember(tm1);
            memberList.addMember(tm2);
            memberList.addMember(tm3);

            List<TemporalMember> result = memberList.filterByMinWeight(0.0f);
            assertEquals(3, result.size());
            assertTrue(result.contains(tm1));
            assertTrue(result.contains(tm2));
            assertTrue(result.contains(tm3));
        }

        @Test
        void testFilterByMinWeight_RaisesExceptionForNegativeWeight() {
            TemporalMemberList memberList = new TemporalMemberList();
            Exception exception = assertThrows(IllegalArgumentException.class,
                    () -> memberList.filterByMinWeight(-1.0f));
            assertEquals("El pes ha de ser positiu", exception.getMessage());
        }
    }

    // -----------------------------------------
    // membersToString
    // -----------------------------------------
    @Nested
    @DisplayName("membersToString (toString)")
    class MembersToStringTests {

        @Test
        void testMembersToString_OK() {
            TemporalMember tm1 = newTemporalMember("12345", "Doertz", "John", 132, 45.3f, -1, 10);
            TemporalMember tm2 = newTemporalMember("12346", "Doeng",  "Jane", 133, 50.0f, -2, 20);
            TemporalMember tm3 = newTemporalMember("12347", "Beam",   "Jim",  134, 55.5f, -3, 30);
            TemporalMemberList memberList = new TemporalMemberList();
            memberList.addMember(tm1);
            memberList.addMember(tm2);
            memberList.addMember(tm3);

            String result = memberList.toString();
            // Build expected from the actual TemporalMember.toString() to avoid coupling to its format
            String expected = tm1.toString() + "\n" + tm2.toString() + "\n" + tm3.toString();
            assertEquals(expected, result);
        }
    }

    // -----------------------------------------
    // progressToString
    // -----------------------------------------
    @Nested
    @DisplayName("progressToString")
    class ProgressToStringTests {

        @Test
        void testProgressToString_OK() {
            TemporalMember tm1 = newTemporalMember("12345", "Doertz", "John", 132, 45.3f, -1, 10);
            TemporalMember tm2 = newTemporalMember("12346", "Doeng",  "Jane", 133, 50.0f, -2, 20);
            TemporalMember tm3 = newTemporalMember("12347", "Beam",   "Jim",  134, 55.5f, -3, 30);

            String d1 = futureDateIso(2);
            String d2 = futureDateIso(3);
            String d3 = futureDateIso(4);

            String key1 = d1 + " Yoga";
            String key2 = d2 + " Cross";
            String key3 = d3 + " Yoga";

            Training t1 = newTraining(2, 30);
            Training t2 = newTraining(3, 45);
            Training t3 = newTraining(4, 60);

            // Add trainings to the underlying Member via TemporalMember.getMember()
            tm1.getMember().addTraining(key1, t1);
            tm2.getMember().addTraining(key2, t2);
            tm3.getMember().addTraining(key3, t3);

            TemporalMemberList memberList = new TemporalMemberList();
            memberList.addMember(tm1);
            memberList.addMember(tm2);
            memberList.addMember(tm3);

            String result = memberList.progressToString();
            String expected = tm1.progressToString() + "\n"
                            + tm2.progressToString() + "\n"
                            + tm3.progressToString();
            assertEquals(expected, result);
        }

        @Test
        void testProgressToString_EmptyListReturnsEmptyString() {
            TemporalMemberList memberList = new TemporalMemberList();
            String result = memberList.progressToString();
            assertEquals("", result);
        }

        @Test
        void testProgressToString_MixedTrainings() {
            TemporalMember tm1 = newTemporalMember("12345", "Doertz", "John", 132, 45.3f, -1, 10);
            TemporalMember tm2 = newTemporalMember("12346", "Doeng",  "Jane", 133, 50.0f, -2, 20);
            TemporalMember tm3 = newTemporalMember("12347", "Beam",   "Jim",  134, 55.5f, -3, 30);

            String d1 = futureDateIso(2);
            String d3 = futureDateIso(4);

            String key1 = d1 + " Yoga";
            String key3 = d3 + " Cross";

            Training t1 = newTraining(2, 30);
            Training t3 = newTraining(4, 60);

            tm1.getMember().addTraining(key1, t1);
            // tm2 has no training
            tm3.getMember().addTraining(key3, t3);

            TemporalMemberList memberList = new TemporalMemberList();
            memberList.addMember(tm1);
            memberList.addMember(tm2);
            memberList.addMember(tm3);

            String result = memberList.progressToString();
            String expected = tm1.progressToString() + "\n" + tm3.progressToString();
            assertEquals(expected, result);
        }
    }
}

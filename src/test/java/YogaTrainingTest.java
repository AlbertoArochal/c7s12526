// File: YogaTrainingTest.java

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("YogaTraining")
class YogaTrainingTest {

    // --- Helpers ---
    private static String futureDateIso() {
        return LocalDate.now().plusDays(2).toString(); // e.g., "2025-09-01"
    }

    // --- Factory ---
    private static YogaTraining newValidYT(String date, int duration, String style) {
        return new YogaTraining(date, duration, style);
    }

    // --- Constructor / Training validation ---
    @Nested
    @DisplayName("Constructor")
    class ConstructorTests {

        @Test
        void testConstructor_OK() {
            String date = futureDateIso();
            YogaTraining yt = newValidYT(date, 45, "Hatha");

            assertEquals("Hatha", yt.getYogaStyle());
            assertEquals(date + " Yoga", yt.getDateAndTrainingType());
        }

        @Test
        void testConstructor_InvalidFormatThrows() {
            String dateTime = futureDateIso() + "T09:30:00"; // not allowed
            assertThrows(IllegalArgumentException.class,
                    () -> newValidYT(dateTime, 30, "Ashtanga"));

            assertThrows(IllegalArgumentException.class,
                    () -> newValidYT("not-a-date", 30, "Ashtanga"));
        }

        @Test
        void testConstructor_NullOrBlankDateThrows() {
            assertThrows(IllegalArgumentException.class,
                    () -> newValidYT(null, 30, "Yin"));
            assertThrows(IllegalArgumentException.class,
                    () -> newValidYT("   ", 30, "Yin"));
        }

        @Test
        void testConstructor_NonPositiveDurationThrows() {
            assertThrows(IllegalArgumentException.class,
                    () -> newValidYT(futureDateIso(), 0, "Restorative"));
            assertThrows(IllegalArgumentException.class,
                    () -> newValidYT(futureDateIso(), -5, "Restorative"));
        }

        @Test
        void testConstructor_NullYogaStyle_OK() {
            YogaTraining yt = newValidYT(futureDateIso(), 30, null);
            assertNull(yt.getYogaStyle());
        }

        @Test
        void testConstructor_BlankYogaStyleThrows() {
            assertThrows(IllegalArgumentException.class,
                    () -> newValidYT(futureDateIso(), 30, "   "));
            assertThrows(IllegalArgumentException.class,
                    () -> newValidYT(futureDateIso(), 30, ""));
        }
    }

    // --- Getter ---
    @Nested
    @DisplayName("Getters")
    class GetterTests {
        @Test
        void testGetYogaStyle_ReturnsValue() {
            YogaTraining yt = newValidYT(futureDateIso(), 60, "Vinyasa");
            assertEquals("Vinyasa", yt.getYogaStyle());
        }
    }

    // --- Setter ---
    @Nested
    @DisplayName("Setters")
    class SetterTests {
        @Test
        void testSetYogaStyle_OK() {
            YogaTraining yt = newValidYT(futureDateIso(), 30, "Hatha");
            yt.setYogaStyle("Ashtanga");
            assertEquals("Ashtanga", yt.getYogaStyle());
        }

        @Test
        void testSetYogaStyle_NullAllowed() {
            YogaTraining yt = newValidYT(futureDateIso(), 30, "Yin");
            yt.setYogaStyle(null);
            assertNull(yt.getYogaStyle());
        }

        @Test
        void testSetYogaStyle_BlankThrows() {
            // Setter does NOT validate (only constructor does)
            YogaTraining yt = newValidYT(futureDateIso(), 30, "Yin");
            assertThrows(IllegalArgumentException.class, () -> yt.setYogaStyle("   "));
        }
    }

    // --- Derived calculations ---
    @Nested
    @DisplayName("Derived calculations")
    class DerivedCalcTests {

        @Test
        void testCalculateBurnedCalories_OK() {
            YogaTraining yt = newValidYT(futureDateIso(), 37, "Flow");
            // 37 * 3.0 = 111.0 -> cast to int = 111
            assertEquals(111, yt.calculateBurnedCalories());
        }

        @Test
        void testCalculateWelfarePoints_OKWithTruncation() {
            YogaTraining yt = newValidYT(futureDateIso(), 31, "Nidra");
            // 31 * 0.8 = 24.8 -> cast -> 24
            assertEquals(24, yt.calculateWelfarePoints());
        }
    }

    // --- Formatting & helpers ---
    @Nested
    @DisplayName("Formatting & helpers")
    class FormattingTests {
        @Test
        void testGetDateAndTrainingType_OK() {
            String date = futureDateIso();
            YogaTraining yt = newValidYT(date, 50, "Kundalini");
            assertEquals(date + " Yoga", yt.getDateAndTrainingType());
        }

        @Test
        void testToString_FormatOK() {
            String date = futureDateIso();
            YogaTraining yt = newValidYT(date, 40, "Hatha");
            // Training.toString() -> "date, duration"
            // YogaTraining.toString(): super + "Yoga" + ", " + yogaStyle
            String expected = date + "," + 40
                    + ",yoga"
                    + "," + "Hatha";
            assertEquals(expected, yt.toString());
        }

        @Test
        void testToString_WithNullYogaStyle() {
            String date = futureDateIso();
            YogaTraining yt = newValidYT(date, 25, null);
            String expected = date + "," + 25
                    + ",yoga"
                    + "," + "null";
            assertEquals(expected, yt.toString());
        }
    }
}

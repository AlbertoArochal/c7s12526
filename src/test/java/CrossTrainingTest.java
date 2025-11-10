// File: CrossTrainingTest.java

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("CrossTraining")
class CrossTrainingTest {

    // --- Helpers ---
    private static String futureDateIso() {
        return LocalDate.now().plusDays(2).toString(); // e.g., "2025-09-01"
    }

    // --- Factory ---
    private static CrossTraining newValidCT(
            String date,
            int duration,
            int rounds,
            int exercisesPerRound,
            int timePerRound,
            int restTimeBetweenRounds
    ) {
        return new CrossTraining(date, duration, rounds, exercisesPerRound, timePerRound, restTimeBetweenRounds);
    }

    // --- Constructor tests ---
    @Nested
    @DisplayName("Constructor")
    class ConstructorTests {

        @Test
        void testConstructor_OK() {
            String date = futureDateIso();
            CrossTraining ct = newValidCT(date, 60, 4, 6, 2, 1);

            assertEquals(4, ct.getRounds());
            assertEquals(6, ct.getExercisesPerRound());
            assertEquals(2, ct.getTimePerRound());
            assertEquals(1, ct.getRestTimeBetweenRounds());
            assertEquals(date + " crossfit", ct.getDateAndTrainingType());
        }

        @Test
        void testConstructor_InvalidFormatThrows() {
            // Now Training expects yyyy-MM-dd (LocalDate). A date-time with 'T' should fail.
            String dateTime = futureDateIso() + "T10:00:00";
            assertThrows(IllegalArgumentException.class,
                    () -> newValidCT(dateTime, 30, 3, 5, 2, 1));

            // Also a random bad string should fail.
            assertThrows(IllegalArgumentException.class,
                    () -> newValidCT("not-a-date", 30, 3, 5, 2, 1));
        }

        @Test
        void testConstructor_NullOrBlankDateThrows() {
            assertThrows(IllegalArgumentException.class,
                    () -> newValidCT(null, 30, 3, 5, 2, 1));
            assertThrows(IllegalArgumentException.class,
                    () -> newValidCT("   ", 30, 3, 5, 2, 1));
        }

        @Test
        void testConstructor_NonPositiveDurationThrows() {
            assertThrows(IllegalArgumentException.class,
                    () -> newValidCT(futureDateIso(), 0, 3, 5, 2, 1));
            assertThrows(IllegalArgumentException.class,
                    () -> newValidCT(futureDateIso(), -10, 3, 5, 2, 1));
        }

        @Test
        void testConstructor_InvalidRoundsThrows() {
            assertThrows(IllegalArgumentException.class,
                    () -> newValidCT(futureDateIso(), 30, 0, 5, 2, 1));
            assertThrows(IllegalArgumentException.class,
                    () -> newValidCT(futureDateIso(), 30, -1, 5, 2, 1));
        }

        @Test
        void testConstructor_InvalidExercisesPerRoundThrows() {
            assertThrows(IllegalArgumentException.class,
                    () -> newValidCT(futureDateIso(), 30, 3, 0, 2, 1));
            assertThrows(IllegalArgumentException.class,
                    () -> newValidCT(futureDateIso(), 30, 3, -4, 2, 1));
        }

        @Test
        void testConstructor_InvalidTimePerRoundThrows() {
            assertThrows(IllegalArgumentException.class,
                    () -> newValidCT(futureDateIso(), 30, 3, 5, 0, 1));
            assertThrows(IllegalArgumentException.class,
                    () -> newValidCT(futureDateIso(), 30, 3, 5, -2, 1));
        }

        @Test
        void testConstructor_InvalidRestTimeThrows() {
            assertThrows(IllegalArgumentException.class,
                    () -> newValidCT(futureDateIso(), 30, 3, 5, 2, -1));
        }

        @Test
        void testConstructor_RestTimeZeroOK() {
            CrossTraining ct = newValidCT(futureDateIso(), 30, 3, 5, 2, 0);
            assertEquals(0, ct.getRestTimeBetweenRounds());
        }
    }

    // --- Getter tests ---
    @Nested
    @DisplayName("Getters")
    class GetterTests {
        @Test
        void testGetters_ReturnStoredValues() {
            CrossTraining ct = newValidCT(futureDateIso(), 45, 5, 7, 3, 2);
            assertEquals(5, ct.getRounds());
            assertEquals(7, ct.getExercisesPerRound());
            assertEquals(3, ct.getTimePerRound());
            assertEquals(2, ct.getRestTimeBetweenRounds());
        }
    }

    // --- Setter tests ---
    @Nested
    @DisplayName("Setters")
    class SetterTests {
        @Test
        void testSetRounds_OK() {
            CrossTraining ct = newValidCT(futureDateIso(), 30, 3, 5, 2, 1);
            ct.setRounds(6);
            assertEquals(6, ct.getRounds());
        }

        @Test
        void testSetRounds_InvalidThrows() {
            CrossTraining ct = newValidCT(futureDateIso(), 30, 3, 5, 2, 1);
            assertThrows(IllegalArgumentException.class, () -> ct.setRounds(0));
            assertThrows(IllegalArgumentException.class, () -> ct.setRounds(-3));
        }

        @Test
        void testSetExercisesPerRound_OK() {
            CrossTraining ct = newValidCT(futureDateIso(), 30, 3, 5, 2, 1);
            ct.setExercisesPerRound(8);
            assertEquals(8, ct.getExercisesPerRound());
        }

        @Test
        void testSetExercisesPerRound_InvalidThrows() {
            CrossTraining ct = newValidCT(futureDateIso(), 30, 3, 5, 2, 1);
            assertThrows(IllegalArgumentException.class, () -> ct.setExercisesPerRound(0));
            assertThrows(IllegalArgumentException.class, () -> ct.setExercisesPerRound(-1));
        }

        @Test
        void testSetTimePerRound_OK() {
            CrossTraining ct = newValidCT(futureDateIso(), 30, 3, 5, 2, 1);
            ct.setTimePerRound(10);
            assertEquals(10, ct.getTimePerRound());
        }

        @Test
        void testSetTimePerRound_InvalidThrows() {
            CrossTraining ct = newValidCT(futureDateIso(), 30, 3, 5, 2, 1);
            assertThrows(IllegalArgumentException.class, () -> ct.setTimePerRound(0));
            assertThrows(IllegalArgumentException.class, () -> ct.setTimePerRound(-2));
        }

        @Test
        void testSetRestTimeBetweenRounds_OK() {
            CrossTraining ct = newValidCT(futureDateIso(), 30, 3, 5, 2, 1);
            ct.setRestTimeBetweenRounds(0);
            assertEquals(0, ct.getRestTimeBetweenRounds());
            ct.setRestTimeBetweenRounds(3);
            assertEquals(3, ct.getRestTimeBetweenRounds());
        }

        @Test
        void testSetRestTimeBetweenRounds_InvalidThrows() {
            CrossTraining ct = newValidCT(futureDateIso(), 30, 3, 5, 2, 1);
            assertThrows(IllegalArgumentException.class, () -> ct.setRestTimeBetweenRounds(-1));
        }
    }

    // --- Derived calculations ---
    @Nested
    @DisplayName("Derived calculations")
    class DerivedCalcTests {

        @Test
        void testCalculateBurnedCalories_OK() {
            // totalTime = rounds * exercises * timePer + (rounds - 1) * rest
            // 3*5*2 + (3-1)*1 = 30 + 2 = 32; calories = 32 * 8 = 256
            CrossTraining ct = newValidCT(futureDateIso(), 30, 3, 5, 2, 1);
            assertEquals(256, ct.calculateBurnedCalories());
        }

        @Test
        void testCalculateWelfarePoints_OK() {
            // 4*3*4 + (4-1)*2 = 48 + 6 = 54; welfare = floor(54 * 0.1) = 5
            CrossTraining ct = newValidCT(futureDateIso(), 30, 4, 3, 4, 2);
            assertEquals(5, ct.calculateWelfarePoints());
        }
    }

    // --- Formatting & helpers ---
    @Nested
    @DisplayName("Formatting & helpers")
    class FormattingTests {
        @Test
        void testGetDateAndTrainingType_OK() {
            String date = futureDateIso();
            CrossTraining ct = newValidCT(date, 30, 3, 5, 2, 1);
            assertEquals(date + " crossfit", ct.getDateAndTrainingType());
        }

        @Test
        void testToString_FormatOK() {
            String date = futureDateIso();
            CrossTraining ct = newValidCT(date, 45, 2, 3, 7, 5);

            // Training.toString() -> "date, duration"
            // CrossTraining.toString(): super + "crossfit" + ", " + rounds + ", " + exercisesPerRound + ", " + timePerRound + ", " + rest
            String expected = date + "," + 45
                    + ",crossfit"
                    + "," + 2
                    + "," + 3
                    + "," + 7
                    + "," + 5;

            assertEquals(expected, ct.toString());
        }
    }
}

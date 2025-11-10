/**
 * YogaTraining represents a yoga practice session.
 * This class extends Training and provides specific implementation for yoga workouts
 * including style-specific properties and calculations for calories burned and welfare points.
 * 
 * Yoga training focuses on mindfulness, flexibility, and mental well-being,
 * which is reflected in the welfare points calculation.
 * 
 * @version 1.0
 */

public class YogaTraining extends Training {

    private String yogaStyle;

    /**
     * Constructs a new YogaTraining session with the specified parameters.
     * 
     * @param date the date of the yoga session
     * @param duration the duration of the yoga session in minutes
     * @param yogaStyle the style of yoga practiced (can be null, but not empty if provided)
     * @throws IllegalArgumentException if yogaStyle is an empty string (but not null)
     */
    public YogaTraining(String date, int duration, String yogaStyle) {
        super(date, duration);
        if (yogaStyle != null && yogaStyle.trim().isEmpty()) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_YOGA_STYLE_EMPTY);
        }
        this.yogaStyle = yogaStyle;
    }

    /**
     * Gets the style of yoga practiced in this session.
     * 
     * @return the yoga style, or null if not specified
     */
    public String getYogaStyle() {
        return yogaStyle;
    }

    /**
     * Sets the style of yoga for this session.
     * 
     * @param yogaStyle the yoga style to set (can be null, but not empty if provided)
     * @throws IllegalArgumentException if yogaStyle is an empty string (but not null)
     */
    public void setYogaStyle(String yogaStyle) {
        if (yogaStyle != null && yogaStyle.trim().isEmpty()) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_YOGA_STYLE_EMPTY);
        }
        this.yogaStyle = yogaStyle;
    }

    /**
     * Calculates the total calories burned during the yoga session.
     * The calculation is based on 3 calories burned per minute of practice.
     * 
     * @return the total calories burned as an integer
     */
    public int calculateBurnedCalories() {
        return (int)(getDuration() * 3.0);
    }

    /**
     * Calculates the welfare points earned from the yoga session.
     * Yoga has a strong positive effect on mental well-being, earning 0.8 points per minute.
     * 
     * @return the welfare points earned as an integer
     */
    public int calculateWelfarePoints() {
        return (int)(getDuration() * 0.8);
    }

    /**
     * Gets the date and training type formatted as a string.
     * 
     * @return a string containing the date followed by " Yoga"
     */
    public String getDateAndTrainingType() {
        return getDate() + " Yoga";
    }

    /**
     * Returns a string representation of the YogaTraining object.
     * 
     * @return a formatted string containing all yoga training details including style
     */
    @Override
    public String toString() {
        return super.toString() + ",yoga," + yogaStyle;
    }
}

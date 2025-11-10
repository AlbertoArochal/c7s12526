import java.time.LocalDate;

/**
 * Abstract base class for all training activities.
 * This class implements the ITraining interface and provides common functionality
 * for all training types including date validation, duration management, and
 * basic training properties.
 * 
 * Concrete subclasses must implement the abstract methods for calculating
 * calories burned, welfare points, and providing training type information.
 * 
 * @version 1.0
 */
public abstract class Training implements ITraining {

    private String date;
    private int duration;

    /**
     * Constructs a new Training with the specified date and duration.
     * 
     * @param date the date of the training in ISO format (YYYY-MM-DD)
     * @param duration the duration of the training in minutes (must be positive)
     * @throws IllegalArgumentException if date format is invalid or duration is not positive
     */
    public Training(String date, int duration) {
        if (date == null || date.isEmpty() || !isCorrectDate(date)) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_DATE_FORMAT_INVALID);
        }
        if (duration <= 0) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_DURATION_POSITIVE);
        }
        this.date = date;
        this.duration = duration;
    }

    /**
     * Validates if the provided date string is in correct ISO format (YYYY-MM-DD).
     * 
     * @param date the date string to validate
     * @return true if the date is valid, false otherwise
     */
    private boolean isCorrectDate(String date) {
        if (date == null || date.isEmpty()) {
            return false;
        }
        try {
            LocalDate.parse(date);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Gets the date of the training session.
     * 
     * @return the training date in ISO format (YYYY-MM-DD)
     */
    public String getDate() {
        return date;
    }

    /**
     * Gets the duration of the training session.
     * 
     * @return the training duration in minutes
     */
    public int getDuration() {
        return duration;
    }

    /**
     * Sets the date of the training session.
     * 
     * @param date the new training date in ISO format (YYYY-MM-DD)
     * @throws IllegalArgumentException if the date format is invalid
     */
    public void setDate(String date) {
        if (date == null || date.isEmpty() || !isCorrectDate(date)) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_DATE_FORMAT_INVALID);
        }
        this.date = date;
    }

    /**
     * Sets the duration of the training session.
     * 
     * @param duration the new training duration in minutes (must be positive)
     * @throws IllegalArgumentException if duration is not positive
     */
    public void setDuration(int duration) {
        if (duration <= 0) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_DURATION_POSITIVE);
        }
        this.duration = duration;
    }

    /**
     * Returns a string representation of the training session.
     * The format includes the date and duration separated by comma.
     * 
     * @return a formatted string containing date and duration
     */
    @Override
    public String toString() {
        return date + "," + duration;
    }
}

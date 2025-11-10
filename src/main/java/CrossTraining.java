/**
 * CrossTraining represents a high-intensity cross-training workout session.
 * This type of training consists of multiple rounds of exercises with specific
 * time durations and rest periods between rounds.
 * 
 * @version 1.0
 */
public class CrossTraining extends Training{ 

    private int rounds;
    private int exercisesPerRound;
    private int timePerRound;
    private int restTimeBetweenRounds;

    /**
     * Constructs a new CrossTraining session with the specified parameters.
     * 
     * @param date the date of the training session
     * @param duration the total duration of the training session in minutes
     * @param rounds the number of rounds (must be greater than 0)
     * @param exercisesPerRound the number of exercises per round (must be greater than 0)
     * @param timePerRound the time per round in minutes (must be greater than 0)
     * @param restTimeBetweenRounds the rest time between rounds in minutes (must be non-negative)
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public CrossTraining(String date, int duration, int rounds, int exercisesPerRound, int timePerRound, int restTimeBetweenRounds) {
        super(date, duration);
        if (rounds <= 0) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_ROUNDS_POSITIVE);
        }
        if (exercisesPerRound <= 0) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_EXERCISES_POSITIVE);
        }
        if (timePerRound <= 0) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_TIME_PER_ROUND_POSITIVE);
        }
        if (restTimeBetweenRounds < 0) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_REST_TIME_NEGATIVE);
        }
        this.rounds = rounds;
        this.exercisesPerRound = exercisesPerRound;
        this.timePerRound = timePerRound;
        this.restTimeBetweenRounds = restTimeBetweenRounds;
    }

    /**
     * Gets the number of rounds in the training session.
     * 
     * @return the number of rounds
     */
    public int getRounds() {
        return rounds;
    }

    /**
     * Gets the number of exercises per round.
     * 
     * @return the number of exercises per round
     */
    public int getExercisesPerRound() {
        return exercisesPerRound;
    }

    /**
     * Gets the time duration per round in minutes.
     * 
     * @return the time per round in minutes
     */
    public int getTimePerRound() {
        return timePerRound;
    }

    /**
     * Gets the rest time between rounds in minutes.
     * 
     * @return the rest time between rounds in minutes
     */
    public int getRestTimeBetweenRounds() {
        return restTimeBetweenRounds;
    }

    /**
     * Sets the number of rounds in the training session.
     * 
     * @param rounds the number of rounds (must be greater than 0)
     * @throws IllegalArgumentException if rounds is less than or equal to 0
     */
    public void setRounds(int rounds) {
        if (rounds <= 0) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_ROUNDS_POSITIVE);
        }
        this.rounds = rounds;
    }

    /**
     * Sets the number of exercises per round.
     * 
     * @param exercisesPerRound the number of exercises per round (must be greater than 0)
     * @throws IllegalArgumentException if exercisesPerRound is less than or equal to 0
     */
    public void setExercisesPerRound(int exercisesPerRound) {
        if (exercisesPerRound <= 0) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_EXERCISES_POSITIVE);
        }
        this.exercisesPerRound = exercisesPerRound;
    }

    /**
     * Sets the time duration per round in minutes.
     * 
     * @param timePerRound the time per round in minutes (must be greater than 0)
     * @throws IllegalArgumentException if timePerRound is less than or equal to 0
     */
    public void setTimePerRound(int timePerRound) {
        if (timePerRound <= 0) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_TIME_PER_ROUND_POSITIVE);
        }
        this.timePerRound = timePerRound;
    }

    /**
     * Sets the rest time between rounds in minutes.
     * 
     * @param restTimeBetweenRounds the rest time between rounds in minutes (must be non-negative)
     * @throws IllegalArgumentException if restTimeBetweenRounds is negative
     */
    public void setRestTimeBetweenRounds(int restTimeBetweenRounds) {
        if (restTimeBetweenRounds < 0) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_REST_TIME_NEGATIVE);
        }
        this.restTimeBetweenRounds = restTimeBetweenRounds;
    }

    /**
     * Calculates the total exercise time (excluding rest time).
     * 
     * @return the total exercise time in minutes
     */
    private int exerciseTotalTime() {
        return rounds * timePerRound;
    }

    /**
     * Calculates the total calories burned during the cross-training session.
     * The calculation is based on 8 calories burned per minute of exercise time.
     * 
     * @return the total calories burned as an integer
     */
    public int calculateBurnedCalories() {
        return exerciseTotalTime() * 8;
    }

    /**
     * Calculates the welfare points earned from the cross-training session.
     * The calculation is based on 10% of the total exercise time.
     * 
     * @return the welfare points earned as an integer
     */
    public int calculateWelfarePoints() {
        return (int)(exerciseTotalTime() * 0.1);
    }

    /**
     * Gets the date and training type formatted as a string.
     * 
     * @return a string containing the date followed by " crossfit"
     */
    public String getDateAndTrainingType() {
        return getDate() + " crossfit";
    }

    /**
     * Returns a string representation of the CrossTraining object.
     * 
     * @return a formatted string containing all training details
     */
    @Override
    public String toString() {
        return super.toString() + ",crossfit," + rounds + "," + exercisesPerRound + "," + timePerRound + "," + restTimeBetweenRounds;
    }
}

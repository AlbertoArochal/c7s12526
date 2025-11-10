import java.util.Map;
import java.util.HashMap;

/**
 * Represents a member with personal details and training progress.
 * <p>
 * This class stores a member's name, last names, ID, height, weight, and a map of training sessions.
 * Training sessions are stored as {@code Training} objects keyed by a combined
 * date-and-training-type string (e.g., {@code "2025-09-12 Yoga"}).
 * It provides methods for adding, updating, checking, and retrieving training entries.
 * </p>
 */
public class Member {
    private String name;
    private String lastNames;
    private String id;
    private int height;
    private float weight;
    private Map<String, Training> progress;

    // Constants for error messages and default values
    
    /**
     * Returns the member's name.
     *
     * @return the name of the member
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the member's last names.
     *
     * @return the last names of the member
     */
    public String getLastNames() {
        return lastNames;
    }

    /**
     * Returns the member's ID.
     *
     * @return the ID of the member
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the member's height.
     *
     * @return the height of the member in centimeters
     */
    public int getHeight() {
        return height;
    }

    /**
     * Returns the member's weight.
     *
     * @return the weight of the member in kilograms
     */
    public float getWeight() {
        return weight;
    }

    /**
     * Constructs a new member with the specified details.
     * The constructor validates the provided data, ensuring no fields are null or empty
     * and that height and weight are positive values.
     *
     * @param name the name of the member
     * @param lastNames the last names of the member
     * @param id the ID of the member
     * @param height the height of the member in centimeters
     * @param weight the weight of the member in kilograms
     * @throws IllegalArgumentException if any of the parameters are invalid (null, empty, or non-positive values)
     */
    public Member(String name, String lastNames, String id, int height, float weight) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_NAME_EMPTY);
        }
        this.name = name;

        if (lastNames == null || lastNames.isEmpty()) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_LASTNAMES_EMPTY);
        }
        this.lastNames = lastNames;

        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_ID_EMPTY);
        }
        this.id = id;

        if (height <= 0) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_HEIGHT_NEGATIVE);
        }
        this.height = height;

        if (weight <= 0) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_WEIGHT_NEGATIVE);
        }
        this.weight = weight;
        this.progress = new HashMap<>();
    }

    /**
     * Checks if the member has a training entry for the specified key.
     *
     * @param dateAndType the combined date-and-training-type key of the session to check
     * @return {@code true} if a training entry exists for the given key; {@code false} otherwise
     * @throws IllegalArgumentException if {@code dateAndType} is null or empty
     */
    public boolean hasTraining(String dateAndType) {
        if (dateAndType == null || dateAndType.isEmpty()) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_DATE_EMPTY);
        }
        return progress.containsKey(dateAndType);
    }

    /**
     * Adds a training session for the member.
     * If an entry already exists for the given key, an exception will be thrown.
     *
     * @param dateAndTrainingType the combined date-and-training-type key (e.g., {@code "2025-09-12 Yoga"})
     * @param training the {@link Training} instance to store
     * @throws IllegalArgumentException if {@code dateAndTrainingType} is null or empty,
     *                                  if {@code training} is {@code null},
     *                                  or if a training entry already exists for the given key
     */
    public void addTraining(String dateAndTrainingType, Training training) {
        if (dateAndTrainingType == null || dateAndTrainingType.isEmpty()) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_DATE_EMPTY);
        }
        if (training == null) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_TRAINING_NULL);
        }
        if (hasTraining(dateAndTrainingType)) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_TRAINING_EXISTS);
        }
        progress.put(dateAndTrainingType, training);
    }

    /**
     * Retrieves the training entry for the specified key.
     *
     * @param dateAndTrainingType the combined date-and-training-type key of the session
     * @return the {@link Training} associated with the specified key
     * @throws IllegalArgumentException if {@code dateAndTrainingType} is null or empty,
     *                                  or if no training entry exists for the given key
     */
    public Training getTraining(String dateAndTrainingType) {
        if (dateAndTrainingType == null || dateAndTrainingType.isEmpty()) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_DATE_EMPTY);
        }
        if (!hasTraining(dateAndTrainingType)) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_TRAINING_NOT_FOUND);
        }
        return progress.get(dateAndTrainingType);
    }

    /**
     * Updates the training entry for the specified key.
     * If no entry exists for the given key, an exception will be thrown.
     *
     * @param dateAndTrainingType the combined date-and-training-type key of the session to update
     * @param training the new {@link Training} to associate with the key
     * @throws IllegalArgumentException if {@code dateAndTrainingType} is null or empty,
     *                                  if {@code training} is {@code null},
     *                                  or if no training entry exists for the given key
     */
    public void updateTraining(String dateAndTrainingType, Training training) {
        if (dateAndTrainingType == null || dateAndTrainingType.isEmpty()) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_DATE_EMPTY);
        }
        if (training == null) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_TRAINING_NULL);
        }
        if (!hasTraining(dateAndTrainingType)) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_TRAINING_UPDATE_NOT_FOUND);
        }
        progress.put(dateAndTrainingType, training);
    }

    /**
     * Exports the member's data (excluding progress) into a comma-separated string.
     * The string format is: {@code name,lastNames,id,height,weight}
     *
     * @return a string representing the member's core data
     */
    @Override
    public String toString() {
        return String.join(",", name, lastNames, id, String.valueOf(height), String.format("%.2f", weight));
    }

    /**
     * Exports the member's training progress as newline-separated, comma-separated entries.
     * <p>
     * Each line contains: {@code memberId,dateAndTrainingType,training.toString()}.
     * </p>
     *
     * @return a string representing the member's training progress
     */
    public String progressToString() {
        StringBuilder sb = new StringBuilder();
        // iterate over map's values only (training objects)
        for (Training training : progress.values()) {
            sb.append(id).append(",").append(training.toString()).append("\n");
        }
        return sb.toString().trim();
    }
}

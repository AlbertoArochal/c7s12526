/**
 * Interface defining the contract for training activities.
 * All training types must implement these core methods to provide
 * consistent behavior for calorie calculation, welfare point calculation,
 * and training identification.
 * 
 * @version 1.0
 */
public interface ITraining {
    
    /**
     * Calculates the total calories burned during the training session.
     * The calculation method may vary depending on the specific training type.
     * 
     * @return the total calories burned as an integer
     */
    int calculateBurnedCalories();
    
    /**
     * Calculates the welfare points earned from the training session.
     * Welfare points are typically based on the training intensity and duration.
     * 
     * @return the welfare points earned as an integer
     */
    int calculateWelfarePoints();
    
    /**
     * Gets the date and training type formatted as a descriptive string.
     * This provides a human-readable identifier for the training session.
     * 
     * @return a string containing the date and training type
     */
    String getDateAndTrainingType();
}

import java.time.LocalDate;

/**
 * TemporalMember represents a gym member with time-bound membership.
 * This class wraps a Member object and adds temporal constraints with
 * start and end dates for the membership period.
 * 
 * @version 1.0
 */
public class TemporalMember {

    private Member member;
    private LocalDate startDate;
    private LocalDate endDate;

    /**
     * Constructs a new TemporalMember with the specified member and date range.
     * 
     * @param member the member to associate with this temporal membership
     * @param startDate the start date of the membership period
     * @param endDate the end date of the membership period
     * @throws IllegalArgumentException if startDate is after endDate
     */
    public TemporalMember(Member member, LocalDate startDate, LocalDate endDate) {
        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_START_DATE_AFTER_END);
        }
        this.member = member;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    /**
     * Gets the name of the member.
     * 
     * @return the member's name
     */
    public String getName() {
        return member.getName();
    }

    /**
     * Gets the last names of the member.
     * 
     * @return the member's last names
     */
    public String getLastNames() {
        return member.getLastNames();
    }

    /**
     * Gets the ID of the member.
     * 
     * @return the member's ID
     */
    public String getId() {
        return member.getId();
    }

    /**
     * Gets the height of the member.
     * 
     * @return the member's height in centimeters
     */
    public int getHeight() {
        return member.getHeight();
    }

    /**
     * Gets the weight of the member.
     * 
     * @return the member's weight in kilograms
     */
    public float getWeight() {
        return member.getWeight();
    }

    /**
     * Gets the member object associated with this temporal membership.
     * 
     * @return the member object
     */
    public Member getMember() {
        return member;
    }

    /**
     * Gets the start date of the membership period.
     * 
     * @return the start date
     */
    public LocalDate getStartDate() {
        return startDate;
    }

    /**
     * Gets the end date of the membership period.
     * 
     * @return the end date
     */
    public LocalDate getEndDate() {
        return endDate;
    }

    /**
     * Changes the end date of the membership period.
     * 
     * @param endDate the new end date for the membership
     */
    public void changeEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    /**
     * Checks if the member's subscription is currently active (vigente).
     * A membership is considered active if the current date is within 
     * the start and end date range (inclusive of start date, exclusive of end date).
     * 
     * @return true if the membership is currently active, false otherwise
     */
    public boolean isMemberVigente() {
        LocalDate now = LocalDate.now();
        return (now.isEqual(startDate) || now.isAfter(startDate)) && now.isBefore(endDate);
    }

    /**
     * Gets the progress information of the member as a formatted string.
     * 
     * @return a string representation of the member's progress
     */
    public String progressToString() {
        return member.progressToString();
    }

    /**
     * Checks if the member has a training session on the specified date and type.
     * 
     * @param dateAndType the date and training type to search for
     * @return true if the member has the specified training, false otherwise
     */
    public boolean hasTraining(String dateAndType) {
        return member.hasTraining(dateAndType);
    }

    /**
     * Adds a training session to the member's training history.
     * 
     * @param dateAndTrainingType the date and type of training to add
     * @param training the training object to associate with the date and type
     */
    public void addTraining(String dateAndTrainingType, Training training) {
        member.addTraining(dateAndTrainingType, training);
    }

    /**
     * Returns a string representation of the TemporalMember object.
     * 
     * @return a formatted string containing member details and membership dates
     */
    @Override
    public String toString() {
        return member.toString() + "," + startDate + "," + endDate;
    }
}

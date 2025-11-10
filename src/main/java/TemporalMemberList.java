import java.util.ArrayList;
import java.util.List;

/**
 * The TemporalMemberList class manages a collection of TemporalMember objects.
 * It provides methods to add, retrieve, and filter temporal members by various criteria.
 * Duplicate members (by ID) are not allowed.
 * 
 * This class specifically handles members with time-bound memberships,
 * allowing operations on members with start and end dates.
 *
 * Typical usage:
 * <pre>
 *   TemporalMemberList memberList = new TemporalMemberList();
 *   memberList.addMember(new TemporalMember(...));
 *   TemporalMember member = memberList.getMember("12345");
 *   List&lt;TemporalMember&gt; filtered = memberList.filterByLastNames("Smith");
 * </pre>
 * 
 * @version 1.0
 */
public class TemporalMemberList {

    private List<TemporalMember> members;

    /**
     * Constructs an empty TemporalMemberList.
     */
    public TemporalMemberList() {
        this.members = new ArrayList<>();
    }

    /**
     * Retrieves a temporal member by their ID.
     *
     * @param id the ID of the temporal member to retrieve
     * @return the TemporalMember with the specified ID
     * @throws IllegalArgumentException if the ID is null, empty, or not found
     */
    public TemporalMember getMember(String id) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_ID_EMPTY);
        }
        for (TemporalMember tm : members) {
            if (tm.getId().equals(id)) {
                return tm;
            }
        }
        throw new IllegalArgumentException(Constants.MESSAGE_ERROR_MEMBER_NOT_FOUND);
    }

    /**
     * Checks if a temporal member with the specified ID exists in the list.
     * 
     * @param id the ID to check for existence
     * @return true if a member with the given ID exists, false otherwise
     */
    private boolean memberExists(String id) {
        for (TemporalMember tm : members) {
            if (tm.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Adds a new temporal member to the list.
     *
     * @param temporalMember the TemporalMember to add
     * @throws IllegalArgumentException if temporalMember is null or a member with the same ID already exists
     */
    public void addMember(TemporalMember temporalMember) {
        if (temporalMember == null) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_TEMPORAL_MEMBER_NULL);
        }
        if (memberExists(temporalMember.getId())) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_MEMBER_EXISTS);
        }
        members.add(temporalMember);
    }

    /**
     * Returns a list of temporal members whose last names contain the given substring (case-insensitive).
     *
     * @param lastNames the substring to search for in last names
     * @return a list of matching TemporalMember objects
     * @throws IllegalArgumentException if lastNames is null
     */
    public List<TemporalMember> filterByLastNames(String lastNames) {
        if (lastNames == null) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_LASTNAMES_NULL);
        }
        List<TemporalMember> filtered = new ArrayList<>();
        for (TemporalMember tm : members) {
            if (tm.getLastNames().toLowerCase().contains(lastNames.toLowerCase())) {
                filtered.add(tm);
            }
        }
        return filtered;
    }

    /**
     * Returns a list of temporal members whose weight is greater than or equal to the specified minimum.
     *
     * @param minWeight the minimum weight to filter by
     * @return a list of matching TemporalMember objects
     * @throws IllegalArgumentException if minWeight is negative
     */
    public List<TemporalMember> filterByMinWeight(float minWeight) {
        if (minWeight < 0) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_MIN_WEIGHT_NEGATIVE);
        }
        List<TemporalMember> filtered = new ArrayList<>();
        for (TemporalMember tm : members) {
            if (tm.getWeight() >= minWeight) {
                filtered.add(tm);
            }
        }
        return filtered;
    }

    /**
     * Returns a string representation of all temporal members in the list, one per line.
     *
     * @return a string with all temporal members' data
     */
    @Override
    public String toString() {
        if (members.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (TemporalMember tm : members) {
            sb.append(tm.toString()).append("\n");
        }
        return sb.toString().trim();
    }

    /**
     * Returns a string representation of all temporal members' progress, one per line.
     * Only includes members that have non-empty progress information.
     *
     * @return a string with all temporal members' progress data
     */
    public String progressToString() {
        StringBuilder sb = new StringBuilder();
        for (TemporalMember tm : members) {
            String progress = tm.progressToString();
            if (progress != null && !progress.isEmpty()) {
                sb.append(progress).append("\n");
            }
        }
        return sb.toString().trim();
    }
}

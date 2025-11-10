import java.util.Scanner;

/**
 * Utility class for handling user input and output in the console.
 * <p>
 * This class provides methods for displaying messages, errors, menus, and 
 * asking for various types of input such as strings, integers, and floats.
 * It also supports formatted display of member lists.
 * </p>
 * 
 * <p>It relies on predefined constants to standardize messages and layout.</p>
 * 
 * @author 
 */
public class UtilsIO {

    private Scanner scanner;

    /**
     * Constructs a UtilsIO object and initializes the input scanner.
     */
    public UtilsIO() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Displays a formatted message with a header and body content.
     * Skips printing if either part is null or empty.
     *
     * @param header the title or heading of the message
     * @param mainText the main body of the message
     */
    public void showAnyMessage(String header, String mainText) {
        if (mainText == null || mainText.isEmpty()
            || header == null || header.isEmpty()) {
            return;
        }
        System.out.println(Constants.EMPTY_SPACE);
        System.out.println(Constants.MESSAGE_SEPARATOR);
        System.out.println(header);
        System.out.println(Constants.MESSAGE_SEPARATOR);
        System.out.println(mainText);
        System.out.println(Constants.EMPTY_SPACE);
    }

    /**
     * Displays a formatted menu using a default menu header.
     *
     * @param menuText the content of the menu to display
     */
    public void showMenu(String menuText) {
        showAnyMessage(Constants.START_MENU_HEADER, menuText);
    }

    /**
     * Displays a formatted error message using a default error header.
     *
     * @param errorText the content of the error message
     */
    public void showError(String errorText) {
        showAnyMessage(Constants.ERROR_HEADER, errorText);
    }

    /**
     * Displays an informational message using a default info header.
     *
     * @param infoText the content of the info message
     */
    public void showInfo(String infoText) {
        showAnyMessage(Constants.INFO_HEADER, infoText);
    }

    /**
     * Prompts the user for any string input and returns it.
     * If the message is null or empty, a default message is used.
     *
     * @param message the prompt shown to the user
     * @return the user’s input as a string
     */
    public String askForAnyString(String message){
        if (message == null || message.isEmpty()) {
            message = Constants.MESSAGE_DEFAULT_ASK_STRING;
        }
        System.out.println(message);
        return scanner.nextLine();
    }

    /**
     * Prompts the user for a non-empty string input.
     * Repeats until valid input is entered.
     *
     * @param message the prompt shown to the user
     * @param errorMessage message shown when the input is empty
     * @return a non-empty string from the user
     */
    public String askForNotEmptyString(String message, String errorMessage) {
        while (true) {
            if (errorMessage == null || errorMessage.isEmpty()) {
                errorMessage = Constants.MESSAGE_DEFAULT_ERROR_STRING;
            }
            String inputText = askForAnyString(message);
            if (!inputText.isEmpty()) {
                return inputText;
            }
            System.out.println(errorMessage);
        }
    }

    /**
     * Prompts the user to enter an integer value.
     * Repeats until a valid integer is entered.
     *
     * @param message prompt shown to the user
     * @param errorMessage message shown when the input is invalid
     * @return a valid integer entered by the user
     */
    public int askForInteger(String message, String errorMessage) {
        if (message == null || message.isEmpty()) {
            message = Constants.MESSAGE_DEFAULT_ASK_INTEGER;
        }
        if (errorMessage == null || errorMessage.isEmpty()) {
            errorMessage = Constants.MESSAGE_DEFAULT_ERROR_INTEGER;
        }
        while (true) {
            System.out.print(message + "\n");
            if (scanner.hasNextInt()) {
                int input = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                return input;
            }
            scanner.nextLine();
            System.out.println(errorMessage);
        }
    }

    /**
     * Prompts the user to enter a floating-point value.
     * Repeats until a valid float is entered.
     *
     * @param message prompt shown to the user
     * @param errorMessage message shown when the input is invalid
     * @return a valid float entered by the user
     */
    public float askForFloat(String message, String errorMessage) {
        if (message == null || message.isEmpty()) {
            message = Constants.MESSAGE_DEFAULT_ASK_FLOAT;
        }
        if (errorMessage == null || errorMessage.isEmpty()) {
            errorMessage = Constants.MESSAGE_DEFAULT_ERROR_FLOAT;
        }
        while (true) {
            System.out.print(message + "\n");
            if (scanner.hasNextFloat()) {
                float input = scanner.nextFloat();
                scanner.nextLine(); // Consume newline
                return input;
            }
            scanner.nextLine();
            System.out.println(errorMessage);
        }
    }

    /**
     * Displays a list of members formatted using a predefined template.
     * Each member must have exactly the expected number of columns.
     *
     * @param membersList the raw string containing all members separated by newline
     */
    public void showMembers(String membersList) {
        if (membersList == null || membersList.isEmpty()) {
            return;
        }
        System.out.println(Constants.EMPTY_SPACE);
        System.out.println(Constants.TEMP_LIN);
        System.out.println(Constants.LIST_HEADER);
        System.out.println(Constants.TEMP_LIN);
        String[] members = membersList.split("\n");
        for (int i = 0; i < members.length; i++) {
            String[] member = members[i].split(",");
            if (member.length == Constants.DEFAULT_COLUMN_NUMBER) {
                try {
                    int height = Integer.parseInt(member[3]);
                    float weight = Float.parseFloat(member[4]);
                    System.out.println(String.format(
                        Constants.MEMBER_BOARD_FORMAT, 
                        member[0], member[1], member[2], height, weight));
                } catch (NumberFormatException e) {
                    continue;
                }
            }
        }
    }
}
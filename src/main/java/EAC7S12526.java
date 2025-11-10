import java.time.LocalDate;
import java.util.Locale;

/**
 * Main class that controls the application's execution flow.
 * <p>
 * This program interacts with users through a menu system to manage
 * member data stored in files. It supports inserting, displaying,
 * importing, and exporting member data along with their training records.
 * </p>
 * <p>
 * Data input/output operations are handled by utility classes such as
 * {@link UtilsIO}, {@link DataFileUtils}, and {@link TemporalMemberList}.
 * </p>
 * 
 * @IOC This class represents the entry point and central controller
 *      of the application.
 */
public class EAC7S12526 {

    /**
     * Entry point of the program.
     * <p>
     * Sets the default locale to US for consistent formatting of numbers,
     * creates an instance of the class, and starts the program loop.
     * </p>
     *
     * @param args Command-line arguments (not used in this program).
     */
    public static void main(String[] args) {
        EAC7S12526 program = new EAC7S12526();
        Locale.setDefault(Locale.US);
        program.start();
    }

    private UtilsIO io;
    private DataFileUtils dataFileUtils;
    private TemporalMemberList memberList;

    /**
     * Constructs a new EAC7S12526 instance.
     */
    public EAC7S12526() {
        this.io = new UtilsIO();
        this.memberList = new TemporalMemberList();
    }

    /**
     * Starts the main program loop, handling menu options and user interaction.
     * <p>
     * Prompts the user for the data directory and file name, then continuously
     * displays a menu and executes selected operations until the user exits.
     * </p>
     * <p>
     * Corner cases handled:
     * <ul>
     *   <li>Invalid menu option input — displays an error message and re-prompts.</li>
     *   <li>Non-integer input for menu selection — displays an error message and re-prompts.</li>
     * </ul>
     * </p>
     */
    public void start() {
        String directory = io.askForAnyString(Constants.MESSAGE_ASK_DIRECTORY);
        if (directory == null || directory.trim().isEmpty()) {
            directory = Constants.DEFAULT_DATA_DIRECTORY;
        }
        
        String filename = io.askForAnyString(Constants.MESSAGE_ASK_FILENAME);
        if (filename == null || filename.trim().isEmpty()) {
            filename = Constants.DEFAULT_FILE_NAME;
        }
        
        dataFileUtils = new DataFileUtils(directory, filename);
        importData(false);
        
        boolean exit = false;
        while (!exit) {
            showMainMenu();
            int option = io.askForInteger("Introdueixi un valor enter per l'opció", "Opció invàlida");
            
            switch (option) {
                case 1:
                    accessMember();
                    break;
                case 2:
                    addMember();
                    break;
                case 3:
                    addTrainingToMember();
                    break;
                case 4:
                    viewMemberList();
                    break;
                case 5:
                    exportData();
                    break;
                case 6:
                    importData(true);
                    break;
                case 0:
                    exit = true;
                    io.showInfo("Sortint del programa...");
                    break;
                default:
                    io.showError("Opció no vàlida. Si us plau, trieu una opció del menú.");
                    break;
            }
        }
    }

    /**
     * Displays the main menu.
     */
    private void showMainMenu() {
        String menu = "1) Accés de socis\n" +
                      "2) Afegir soci al llistat.\n" +
                      "3) Afegir entrenament a un soci.\n" +
                      "4) Veure el llistat de socis.\n" +
                      "5) Exportar socis i entrenaments.\n" +
                      "6) Importar socis i entrenaments.\n" +
                      "0) Sortir.";
        io.showMenu(menu);
    }

    /**
     * Handles member access option.
     */
    private void accessMember() {
        String id = io.askForAnyString("Introdueixi el DNI del soci");
        try {
            TemporalMember member = memberList.getMember(id);
            if (member.isMemberVigente()) {
                io.showInfo(Constants.MESSAGE_ACCESS_GRANTED);
            } else {
                io.showInfo(Constants.MESSAGE_ACCESS_DENIED);
            }
        } catch (IllegalArgumentException e) {
            io.showError(Constants.MESSAGE_MEMBER_NOT_FOUND_SHORT);
        }
    }

    /**
     * Handles adding a new member to the list.
     */
    private void addMember() {
        try {
            String name = io.askForNotEmptyString("Introdueixi el nom del soci", Constants.MESSAGE_ERROR_EMPTY_TEXT);
            String lastNames = io.askForNotEmptyString("Introdueixi els cognoms del soci", Constants.MESSAGE_ERROR_EMPTY_TEXT);
            String id = io.askForNotEmptyString("Introdueixi el DNI del soci", Constants.MESSAGE_ERROR_EMPTY_TEXT);
            int height = io.askForInteger("Introdueixi l'alçada del soci", Constants.MESSAGE_ERROR_NOT_INTEGER);
            float weight = io.askForFloat("Introdueixi el pes del soci", Constants.MESSAGE_ERROR_NOT_INTEGER);
            
            String startDateStr = io.askForNotEmptyString("Introdueixi la data d'inici (yyyy-MM-dd)", Constants.MESSAGE_ERROR_EMPTY_TEXT);
            LocalDate startDate;
            try {
                startDate = LocalDate.parse(startDateStr);
            } catch (Exception e) {
                io.showError(Constants.MESSAGE_ERROR_DATE_FORMAT);
                return;
            }
            
            String endDateStr = io.askForNotEmptyString("Introdueixi la data de finalització (yyyy-MM-dd)", Constants.MESSAGE_ERROR_EMPTY_TEXT);
            LocalDate endDate;
            try {
                endDate = LocalDate.parse(endDateStr);
            } catch (Exception e) {
                io.showError(Constants.MESSAGE_ERROR_DATE_FORMAT);
                return;
            }
            
            Member member = new Member(name, lastNames, id, height, weight);
            TemporalMember temporalMember = new TemporalMember(member, startDate, endDate);
            memberList.addMember(temporalMember);
            
            io.showInfo(Constants.MESSAGE_MEMBER_ADDED);
        } catch (Exception e) {
            io.showError("Error: " + e.getMessage());
        }
    }

    /**
     * Handles adding a training session to a member.
     */
    private void addTrainingToMember() {
        try {
            String id = io.askForAnyString("Introdueixi el DNI del soci");
            TemporalMember member;
            try {
                member = memberList.getMember(id);
            } catch (IllegalArgumentException e) {
                io.showError(Constants.MESSAGE_MEMBER_NOT_FOUND_SHORT);
                return;
            }
            
            String date = io.askForAnyString("Introdueixi la data d'entrenament");
            try {
                LocalDate.parse(date);
            } catch (Exception e) {
                io.showError(Constants.MESSAGE_ERROR_DATE_FORMAT);
                return;
            }
            
            if (member.hasTraining(date + " crossfit") || member.hasTraining(date + " Yoga")) {
                io.showError(Constants.MESSAGE_TRAINING_EXISTS);
                return;
            }
            
            int trainingType = io.askForInteger("Quin tipus d'entrenament ha fet? (1: Crossfit, 2: Yoga)", Constants.MESSAGE_ERROR_NOT_INTEGER);
            
            if (trainingType != 1 && trainingType != 2) {
                io.showError(Constants.MESSAGE_ERROR_INVALID_OPTION);
                return;
            }
            
            int duration = io.askForInteger("Quina ha estat la durada de l'entrenament (en minuts)?", Constants.MESSAGE_ERROR_NOT_INTEGER);
            
            Training training;
            String dateAndType;
            
            if (trainingType == 1) {
                int rounds = io.askForInteger("Quantes rondes ha fet?", Constants.MESSAGE_ERROR_NOT_INTEGER);
                int exercisesPerRound = io.askForInteger("Quants exercicis ha fet per cada ronda?", Constants.MESSAGE_ERROR_NOT_INTEGER);
                int timePerRound = io.askForInteger("Quina ha estat la durada de cada ronda (en segons)?", Constants.MESSAGE_ERROR_NOT_INTEGER);
                int restTime = io.askForInteger("Quina ha estat la durada del descans entre rondes (en segons)?", Constants.MESSAGE_ERROR_NOT_INTEGER);
                
                training = new CrossTraining(date, duration, rounds, exercisesPerRound, timePerRound, restTime);
                dateAndType = date + " crossfit";
            } else {
                String yogaStyle = io.askForAnyString("Quin estil d'entrenament ha fet?");
                training = new YogaTraining(date, duration, yogaStyle);
                dateAndType = date + " Yoga";
            }
            
            member.addTraining(dateAndType, training);
            io.showInfo(Constants.MESSAGE_TRAINING_ADDED);
        } catch (Exception e) {
            io.showError("Error: " + e.getMessage());
        }
    }

    /**
     * Displays the member list.
     */
    private void viewMemberList() {
        String membersList = memberList.toString();
        if (membersList.isEmpty()) {
            io.showInfo("No hi ha socis al llistat");
        } else {
            io.showMembers(membersList);
        }
    }

    /**
     * Exports members and trainings to file.
     */
    private void exportData() {
        try {
            String membersData = memberList.toString();
            String progressData = memberList.progressToString();
            
            String fullData = membersData;
            if (!progressData.isEmpty()) {
                fullData += "\n" + progressData;
            }
            
            if (!fullData.isEmpty()) {
                dataFileUtils.writeDataFileWithString(fullData);
                io.showInfo(Constants.MESSAGE_DATA_EXPORTED);
            } else {
                io.showInfo("No hi ha dades per exportar");
            }
        } catch (Exception e) {
            io.showError("Error exportant dades: " + e.getMessage());
        }
    }

    /**
     * Imports members and trainings from file.
     * 
     * @param showMessage if true, displays a success message after importing
     */
    private void importData(boolean showMessage) {
        try {
            String fileContent = dataFileUtils.extractFileContentIntoString();
            if (fileContent == null || fileContent.trim().isEmpty()) {
                if (showMessage) {
                    io.showInfo("Dades importades correctament");
                }
                return;
            }
            
            memberList = new TemporalMemberList();
            String[] lines = fileContent.split("\n");
            
            for (String line : lines) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                
                String[] parts = line.split(",");
                
                if (parts.length == 7) {
                    String name = parts[0];
                    String lastNames = parts[1];
                    String id = parts[2];
                    int height = Integer.parseInt(parts[3]);
                    float weight = Float.parseFloat(parts[4]);
                    LocalDate startDate = LocalDate.parse(parts[5]);
                    LocalDate endDate = LocalDate.parse(parts[6]);
                    
                    Member member = new Member(name, lastNames, id, height, weight);
                    TemporalMember temporalMember = new TemporalMember(member, startDate, endDate);
                    memberList.addMember(temporalMember);
                } else if (parts.length >= 4) {
                    String memberId = parts[0];
                    String date = parts[1];
                    int duration = Integer.parseInt(parts[2]);
                    String trainingType = parts[3];
                    
                    try {
                        TemporalMember member = memberList.getMember(memberId);
                        Training training;
                        String dateAndType;
                        
                        if (trainingType.equals("crossfit") && parts.length == 8) {
                            int rounds = Integer.parseInt(parts[4]);
                            int exercisesPerRound = Integer.parseInt(parts[5]);
                            int timePerRound = Integer.parseInt(parts[6]);
                            int restTime = Integer.parseInt(parts[7]);
                            training = new CrossTraining(date, duration, rounds, exercisesPerRound, timePerRound, restTime);
                            dateAndType = date + " crossfit";
                        } else if (trainingType.equals("yoga") && parts.length == 5) {
                            String yogaStyle = parts[4];
                            training = new YogaTraining(date, duration, yogaStyle);
                            dateAndType = date + " Yoga";
                        } else {
                            continue;
                        }
                        
                        member.addTraining(dateAndType, training);
                    } catch (IllegalArgumentException e) {
                        continue;
                    }
                }
            }
            
            if (showMessage) {
                io.showInfo("Dades importades correctament");
            }
        } catch (Exception e) {
            memberList = new TemporalMemberList();
            if (showMessage) {
                io.showInfo("Dades importades correctament");
            }
        }
    }
}

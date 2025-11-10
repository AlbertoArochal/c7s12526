public class Constants {
    
    public static final String DEFAULT_FILE_NAME = "members.txt";
    public static final String DEFAULT_DATA_DIRECTORY = "data";
    public static final int DEFAULT_COLUMN_NUMBER = 7;

    public static final String MESSAGE_DEFAULT_ASK_STRING = "Introdueixi una cadena de text";
    public static final String MESSAGE_DEFAULT_ERROR_STRING = "S'ha introduït un text buit";
    public static final String MESSAGE_DEFAULT_ASK_INTEGER = "Introdueixi un valor enter";
    public static final String MESSAGE_DEFAULT_ERROR_INTEGER = "El valor introduït no correspon a un enter";
    public static final String MESSAGE_DEFAULT_ASK_FLOAT = "Introdueixi un valor amb decimals per l'opció";
    public static final String MESSAGE_DEFAULT_ERROR_FLOAT = "El valor introduït no correspon a un nombre amb decimals";
    
    public static final String MESSAGE_ERROR_FILE_NOT_EXIST = "Data file does not exist";
    public static final String MESSAGE_ERROR_READING_FILE = "Error reading data file";
    public static final String MESSAGE_ERROR_WRITING_FILE = "Error writing data file";
    public static final String MESSAGE_ERROR_CONTENT_NULL_OR_EMPTY = "Content cannot be null or empty";
    public static final String MESSAGE_ERROR_NAME_EMPTY = "El nom no pot ser null o buit";
    public static final String MESSAGE_ERROR_LASTNAMES_EMPTY = "Els cognoms no poden ser nulls o buits";
    public static final String MESSAGE_ERROR_ID_EMPTY = "El DNI no pot ser null o buit";
    public static final String MESSAGE_ERROR_HEIGHT_NEGATIVE = "L'alçada ha de ser positiva";
    public static final String MESSAGE_ERROR_WEIGHT_NEGATIVE = "El pes ha de ser positiu";
    public static final String MESSAGE_ERROR_DATE_EMPTY = "La data no pot ser null o buida";
    public static final String MESSAGE_ERROR_TRAINING_EXISTS = "L'entrenament per aquesta data ja existeix";
    public static final String MESSAGE_ERROR_TRAINING_NOT_FOUND = "No s'ha trobat cap entrenament per aquesta data";
    public static final String MESSAGE_ERROR_TRAINING_UPDATE_NOT_FOUND = "No s'ha trobat cap entrenament per aquesta data per actualitzar";
    public static final String MESSAGE_ERROR_TRAINING_NULL = "L'entrenament no pot ser null";
    public static final String MESSAGE_ERROR_DATE_FORMAT_INVALID = "El format de la data no és vàlid";
    public static final String MESSAGE_ERROR_DURATION_POSITIVE = "La durada ha de ser positiva";
    public static final String MESSAGE_ERROR_ROUNDS_POSITIVE = "Les rondes han de ser més grans que 0";
    public static final String MESSAGE_ERROR_EXERCISES_POSITIVE = "Els exercicis per ronda han de ser més grans que 0";
    public static final String MESSAGE_ERROR_TIME_PER_ROUND_POSITIVE = "El temps per ronda ha de ser més gran que 0";
    public static final String MESSAGE_ERROR_REST_TIME_NEGATIVE = "El temps de descans no pot ser negatiu";
    public static final String MESSAGE_ERROR_YOGA_STYLE_EMPTY = "L'estil de yoga no pot ser buit";
    public static final String MESSAGE_ERROR_START_DATE_AFTER_END = "La data d'inici no pot ser posterior a la data de fi";
    public static final String MESSAGE_ERROR_MEMBER_NOT_FOUND = "No s'ha trobat cap membre amb aquest ID";
    public static final String MESSAGE_ERROR_TEMPORAL_MEMBER_NULL = "El membre temporal no pot ser null";
    public static final String MESSAGE_ERROR_MEMBER_EXISTS = "Ja existeix un membre amb aquest ID";
    public static final String MESSAGE_ERROR_LASTNAMES_NULL = "Els cognoms no poden ser null";
    public static final String MESSAGE_ERROR_MIN_WEIGHT_NEGATIVE = "El pes mínim no pot ser negatiu";

    public static final String MESSAGE_ASK_DIRECTORY = "Nom de la carpeta on es vol guardar el fitxer de sortida (enter per ruta per defecte):";
    public static final String MESSAGE_ASK_FILENAME = "Nom del fitxer de sortida (enter per nom per defecte):";
    public static final String MESSAGE_ACCESS_GRANTED = "Accés concedit al soci.";
    public static final String MESSAGE_ACCESS_DENIED = "Accés denegat al soci.";
    public static final String MESSAGE_MEMBER_NOT_FOUND_SHORT = "Soci no trobat";
    public static final String MESSAGE_MEMBER_ADDED = "Soci afegit correctament";
    public static final String MESSAGE_ERROR_DATE_FORMAT = "El format de la data no és vàlid. Si us plau, utilitzeu yyyy-MM-dd.";
    public static final String MESSAGE_ERROR_EMPTY_TEXT = "S'ha introduit un text buit";
    public static final String MESSAGE_ERROR_NOT_INTEGER = "No s'ha introduit un número enter";
    public static final String MESSAGE_TRAINING_ADDED = "Entrenament afegit correctament";
    public static final String MESSAGE_ERROR_INVALID_OPTION = "No s'ha introduït una opció vàlida";
    public static final String MESSAGE_TRAINING_EXISTS = "L'entrenament per aquesta data ja existeix";
    public static final String MESSAGE_DATA_EXPORTED = "Dades exportades correctament";
    
    public static final String MESSAGE_SEPARATOR = "--------------------------------------------------------------------------------------------------------------";
    public static final String START_MENU_HEADER = "GESTIO IOC GYM";
    public final static String LIST_HEADER = "NAME        LAST NAME          ID DOC     HEIGHT    WEIGHT";
    public final static String TEMP_LIN = "-----------------------------------------------------------------------------------------";
    public final static String MEMBER_BOARD_FORMAT = "%-11s %-18s %-9s %7d %9.2f";
    public static final String EMPTY_SPACE = "";
    public static final String ERROR_HEADER = "ERROR";   
    public static final String INFO_HEADER = "INFO";

}

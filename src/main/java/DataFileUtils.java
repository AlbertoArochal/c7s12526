import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Utility class for handling member data files and their containing directories.
 * <p>
 * This class manages creation, deletion, and data insertion in text files that store member information.
 * It also provides methods for retrieving file contents and checking file existence.
 * </p>
 * 
 * <p>The class assumes that each member's record contains name, last name, ID, height, weight, and timestamp.</p>
 */
public class DataFileUtils {

    private final String dataDirectoryName;
    private final String dataFileName;

    /**
     * Constructs a DataFileUtils instance with the given directory and file name.
     * If any of the parameters are null or empty, default values are used.
     *
     * @param dataDirectoryName Name of the data folder
     * @param dataFileName Name of the file to read/write member data
     */
    public DataFileUtils(String dataDirectoryName, String dataFileName) {
        if (dataDirectoryName == null || dataDirectoryName.isEmpty()) {
            dataDirectoryName = Constants.DEFAULT_DATA_DIRECTORY;
        }
        if (dataFileName == null || dataFileName.isEmpty()) {
            dataFileName = Constants.DEFAULT_FILE_NAME;
        }
        this.dataDirectoryName = dataDirectoryName;
        this.dataFileName = dataFileName;
        initializeDirectoryAndFile();
    }

    /**
     * Initializes the data directory and file, creating them if they do not exist.
     */
    private void initializeDirectoryAndFile() {
        createDataDirectory();
        createDataFile();
    }

    /**
     * Creates the data directory if it does not already exist.
     *
     * @return true if the directory was successfully created; false otherwise
     */
    private boolean createDataDirectory() {
        if (dataDirectoryExists()) {
            return false;
        }
        File directory = new File(getDataDirectoryPath());
        try {
            directory.mkdir();
            return true;
        } catch (SecurityException se) {
            return false;
        }
    }

    /**
     * Creates the data file if it does not already exist.
     *
     * @return true if the file was successfully created; false otherwise
     */
    public boolean createDataFile() {
        if (dataFileExists()) {
            return false;
        }
        File dataFile = new File(getDataFilePath());
        try {
            dataFile.createNewFile();
            return true;
        } catch (IOException | SecurityException e) {
            return false;
        }
    }

    /**
     * Returns the absolute path of the data directory.
     *
     * @return full path of the data directory
     */
    public String getDataDirectoryPath() {
        return System.getProperty("user.dir") + File.separator + dataDirectoryName;
    }

    /**
     * Returns the absolute path of the data file.
     *
     * @return full path of the data file
     */
    public String getDataFilePath() {
        return getDataDirectoryPath().concat(File.separator).concat(dataFileName);
    }

    /**
     * Checks if the data directory exists.
     *
     * @return true if the directory exists; false otherwise
     */
    private boolean dataDirectoryExists() {
        File dataFolder = new File(getDataDirectoryPath());
        return dataFolder.exists() && dataFolder.isDirectory();
    }

    /**
     * Checks if the data file exists and has non-zero size.
     *
     * @return true if the file exists; false otherwise
     */
    private boolean dataFileExists() {
        File dataFile = new File(getDataFilePath());
        return dataFile.exists() && dataFile.isFile();
    }

    /**
     * Deletes the data directory if it exists.
     *
     * @return true if the directory was successfully deleted; false otherwise
     */
    public boolean deleteDataFolder() {
        if (!dataDirectoryExists()) {
            return false;
        }
        File dataFolder = new File(getDataDirectoryPath());
        try {
            return dataFolder.delete();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Deletes the data file if it exists.
     *
     * @return true if the file was successfully deleted; false otherwise
     */
    public boolean deleteDataFile() {
        if (!dataFileExists()) {
            return false;
        }
        File fFile = new File(getDataFilePath());
        try {
            return fFile.delete();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Reads and returns the full contents of the data file as a String.
     *
     * @return a string containing all lines from the file
     * @throws IllegalStateException if the data file does not exist or is unreadable
     */
    public String extractFileContentIntoString() {
        if (!dataFileExists()) {
            throw new IllegalStateException(Constants.MESSAGE_ERROR_FILE_NOT_EXIST);
        }
        String content = "";
        try {
            BufferedReader reader = new BufferedReader(new FileReader(getDataFilePath()));
            String line;
            while ((line = reader.readLine()) != null) {
                content += line + "\n";
            }
            reader.close();
        } catch (IOException e) {
            throw new IllegalStateException(Constants.MESSAGE_ERROR_READING_FILE);
        }
        return content;
    }

    /**
     * Inserts a new member record into the data file, appending a timestamp.
     * <p>
     * The method checks input validity and creates the file if needed.
     * </p>
     *
     * @param content the content to write
     * @throws IllegalArgumentException if the content is null or empty
     * @throws IllegalStateException if an error occurs while writing to the file
     */
    public void writeDataFileWithString(String content) {
        if (content == null || content.isEmpty()) {
            throw new IllegalArgumentException(Constants.MESSAGE_ERROR_CONTENT_NULL_OR_EMPTY);
        }
        content += "\n";
        
        if (!dataFileExists()) {
            initializeDirectoryAndFile();
        }
        else {
            deleteDataFile();
        }

        String filePath = getDataFilePath();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath, true))) {
            bw.write(content);
            bw.close();
        } catch (IOException e) {
            throw new IllegalStateException(Constants.MESSAGE_ERROR_WRITING_FILE);
        }
    }
}
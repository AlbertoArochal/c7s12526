import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.util.Comparator;
import java.util.Locale;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class DataFileUtilsTest {

    private final String TEST_DIR_NAME = "temp_dir";
    private final String TEST_FILE_NAME = "test_file.txt";


    @BeforeAll
    public static void setUpClass() {
        Locale.setDefault(Locale.US);
    }

    @BeforeEach
    public void setUp() throws IOException {

    }

    @AfterEach
    public void tearDown() throws IOException {
        deleteTestDirectory(TEST_DIR_NAME);   
    }

    /**
     * Test of constructor, of class DataFileUtils.
     */

    @Test
    void testConstructorWithNullValuesUsesDefaults() {
        DataFileUtils fileUtils = new DataFileUtils(null, null);
        // folder path is correct
        assertEquals(Paths.get(System.getProperty("user.dir"), Constants.DEFAULT_DATA_DIRECTORY).toString(),
                fileUtils.getDataDirectoryPath());        
        // folder exists
        assertTrue(Files.exists(Paths.get(fileUtils.getDataDirectoryPath())));
        // data path is correct
        assertEquals(Paths.get(System.getProperty("user.dir"), Constants.DEFAULT_DATA_DIRECTORY, Constants.DEFAULT_FILE_NAME).toString(),
                fileUtils.getDataFilePath());
        // data file exists
        assertTrue(Files.exists(Paths.get(fileUtils.getDataFilePath())));
    }

    @Test
    void testConstructorWithEmptyValuesUsesDefaults() {
        DataFileUtils fileUtils = new DataFileUtils("", "");
        // folder path uses default when empty
        assertEquals(Paths.get(System.getProperty("user.dir"), Constants.DEFAULT_DATA_DIRECTORY).toString(),
                fileUtils.getDataDirectoryPath());
        // data path uses default when empty
        assertEquals(Paths.get(System.getProperty("user.dir"), Constants.DEFAULT_DATA_DIRECTORY, Constants.DEFAULT_FILE_NAME).toString(),
                fileUtils.getDataFilePath());
    }

    @Test
    void testConstructorWithMixedNullEmpty() {
        DataFileUtils fileUtils1 = new DataFileUtils(null, "");
        DataFileUtils fileUtils2 = new DataFileUtils("", null);
        
        // Both should use defaults
        assertEquals(Paths.get(System.getProperty("user.dir"), Constants.DEFAULT_DATA_DIRECTORY).toString(),
                fileUtils1.getDataDirectoryPath());
        assertEquals(Paths.get(System.getProperty("user.dir"), Constants.DEFAULT_DATA_DIRECTORY).toString(),
                fileUtils2.getDataDirectoryPath());
    }

    @Test
    void testConstructorWithCustomDirectoryAndFileName() {
        DataFileUtils customFileUtils = new DataFileUtils(TEST_DIR_NAME, TEST_FILE_NAME);
        // folder path is correct
        assertEquals(Paths.get(System.getProperty("user.dir"), TEST_DIR_NAME).toString(),
                customFileUtils.getDataDirectoryPath());
        // folder exists
        assertTrue(Files.exists(Paths.get(customFileUtils.getDataDirectoryPath())));
        // data path is correct
        assertEquals(Paths.get(System.getProperty("user.dir"), TEST_DIR_NAME, TEST_FILE_NAME).toString(),
                customFileUtils.getDataFilePath());
        // data file exists
        assertTrue(Files.exists(Paths.get(customFileUtils.getDataFilePath())));
        deleteTestDirectory(TEST_DIR_NAME);
    }

    /**
     * Test of deleteDataFolder method, of class DataFileUtils.
     */

    @Test
    void testDeleteDataFolder_SuccessIfEmpty() {
        DataFileUtils customFileUtils = new DataFileUtils(TEST_DIR_NAME, TEST_FILE_NAME);
        try {
            Files.delete(Paths.get(customFileUtils.getDataFilePath()));
            assertTrue(customFileUtils.deleteDataFolder());
            assertFalse(Files.exists(Paths.get(customFileUtils.getDataDirectoryPath())));
        } catch(Exception e) {
                assertTrue(false);
        }
    }

    @Test
    void testDeleteDataFolder_FalseIfNotEmpty() {
        DataFileUtils customFileUtils = new DataFileUtils(TEST_DIR_NAME, TEST_FILE_NAME);
        assertFalse(customFileUtils.deleteDataFolder());
        assertTrue(Files.exists(Paths.get(customFileUtils.getDataFilePath())));
        assertTrue(Files.exists(Paths.get(customFileUtils.getDataDirectoryPath())));
    }

    @Test
    void testDeleteDataFolder_ReturnsFalseWhenDirectoryDoesNotExist() {
        DataFileUtils customFileUtils = new DataFileUtils(TEST_DIR_NAME, TEST_FILE_NAME);
        // Delete directory first
        deleteTestDirectory(TEST_DIR_NAME);
        // Now try to delete non-existent directory
        assertFalse(customFileUtils.deleteDataFolder());
    }

    /**
     * Test of createDataFile method, of class DataFileUtils.
     */

    @Test
    void testCreateDataFile_Success() {
        DataFileUtils customFileUtils = new DataFileUtils(TEST_DIR_NAME, TEST_FILE_NAME);
        assertTrue(Files.exists(Paths.get(customFileUtils.getDataFilePath())));
        try {
            Files.delete(Paths.get(customFileUtils.getDataFilePath()));
            assertFalse(Files.exists(Paths.get(customFileUtils.getDataFilePath())));
            assertTrue(customFileUtils.createDataFile());
            assertTrue(Files.exists(Paths.get(customFileUtils.getDataFilePath())));
        } catch (Exception e){
            assertTrue(false);
        }
    }

    @Test
    void testCreateDataFile_FalseIfFileExists() {
        DataFileUtils customFileUtils = new DataFileUtils(TEST_DIR_NAME, TEST_FILE_NAME);
        assertTrue(Files.exists(Paths.get(customFileUtils.getDataFilePath())));
        assertFalse(customFileUtils.createDataFile());
    }

    /**
     * Test of deleteDataFile method, of class DataFileUtils.
     */

    @Test
    void testDeleteDataFile_Success() {
        DataFileUtils customFileUtils = new DataFileUtils(TEST_DIR_NAME, TEST_FILE_NAME);
        assertTrue(customFileUtils.deleteDataFile());
        assertFalse(Files.exists(Paths.get(customFileUtils.getDataFilePath())));
    }

    @Test
    void testDeleteDataFile_NotExists_ReturnsFalse() {
        DataFileUtils customFileUtils = new DataFileUtils(TEST_DIR_NAME, TEST_FILE_NAME);
        try {
            Files.delete(Paths.get(customFileUtils.getDataFilePath()));
            assertFalse(customFileUtils.deleteDataFile());
            assertFalse(Files.exists(Paths.get(customFileUtils.getDataFilePath())));
        } catch (Exception e) {
            assertTrue(false);
        }
    }

    /**
     * Test of extractMembersListFromFile method, of class DataFileUtils.
     */
    
    @Test
    void testExtractMembersListFromFile_EmptyFile() throws IOException {
        DataFileUtils customFileUtils = new DataFileUtils(TEST_DIR_NAME, TEST_FILE_NAME);
        String content = customFileUtils.extractFileContentIntoString();
        assertEquals("", content.trim());
    }

    @Test
    void testExtractMembersListFromFile_WithContent() throws IOException {
        DataFileUtils customFileUtils = new DataFileUtils(TEST_DIR_NAME, TEST_FILE_NAME);
        String expectedContent = "Line 1\nLine 2\nLine 3";
        Files.write(Paths.get(customFileUtils.getDataFilePath()), expectedContent.getBytes());

        String actualContent = customFileUtils.extractFileContentIntoString();
        assertEquals(expectedContent, actualContent.trim());
    }

    @Test
    void testExtractMembersListFromFile_WhenFileDoesNotExist_ThrowsException() {
        DataFileUtils customFileUtils = new DataFileUtils(TEST_DIR_NAME, TEST_FILE_NAME);
        customFileUtils.deleteDataFile();
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            customFileUtils.extractFileContentIntoString();
        });
        assertEquals("Data file does not exist", exception.getMessage());
    }

    @Test
    void testExtractMembersListFromFile_WithSingleLine() throws IOException {
        DataFileUtils customFileUtils = new DataFileUtils(TEST_DIR_NAME, TEST_FILE_NAME);
        String expectedContent = "Single line content";
        Files.write(Paths.get(customFileUtils.getDataFilePath()), expectedContent.getBytes());

        String actualContent = customFileUtils.extractFileContentIntoString();
        assertEquals(expectedContent, actualContent.trim());
    }

    /**
     * Test of writeDataFileWithString method, of class DataFileUtils.
     */

    @Test
    void testWriteDataFileWithString() {
        DataFileUtils customFileUtils = new DataFileUtils(TEST_DIR_NAME, TEST_FILE_NAME);
        Member member = new Member("John", "Doe", "12345", 180, 75.5f);
        customFileUtils.writeDataFileWithString(member.toString());
        String content = customFileUtils.extractFileContentIntoString();
        assertNotNull(content);
        assertTrue(content.contains("John,Doe,12345,180,75.5"));
    }

    @Test
    void testWriteDataFileWithString_NullParameters_ThrowsException() {
        DataFileUtils customFileUtils = new DataFileUtils(TEST_DIR_NAME, TEST_FILE_NAME);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            customFileUtils.writeDataFileWithString(null);
        });
        assertEquals("Content cannot be null or empty", exception.getMessage());
    }

    @Test
    void testWriteDataFileWithString_EmptyParameters_ThrowsException() {
        DataFileUtils customFileUtils = new DataFileUtils(TEST_DIR_NAME, TEST_FILE_NAME);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            customFileUtils.writeDataFileWithString("");
        });
        assertEquals("Content cannot be null or empty", exception.getMessage());
    }

    @Test
    void testWriteDataFileWithString_WhenFolderDoesNotExist_CreatesFileAndInserts() {
        DataFileUtils customFileUtils = new DataFileUtils(TEST_DIR_NAME, TEST_FILE_NAME);
        Member member = new Member("John", "Doe", "12345", 180, 75.5f);
        try {
            deleteTestDirectory(TEST_DIR_NAME);
            assertFalse(Files.exists(Paths.get(customFileUtils.getDataDirectoryPath())));
            assertFalse(Files.exists(Paths.get(customFileUtils.getDataFilePath())));
            customFileUtils.writeDataFileWithString(member.toString());
            assertTrue(Files.exists(Paths.get(customFileUtils.getDataDirectoryPath())));
            assertTrue(Files.exists(Paths.get(customFileUtils.getDataFilePath())));
        } catch (Exception e) {
            assertTrue(false);
        }
    }
    @Test
    void testWriteDataFileWithString_WhenFileDoesNotExist_CreatesFileAndInserts() {
        DataFileUtils customFileUtils = new DataFileUtils(TEST_DIR_NAME, TEST_FILE_NAME);
        Member member = new Member("John", "Doe", "12345", 180, 75.5f);
        try {
            Files.delete(Paths.get(customFileUtils.getDataFilePath()));
            assertFalse(Files.exists(Paths.get(customFileUtils.getDataFilePath())));
            customFileUtils.writeDataFileWithString(member.toString());
            assertTrue(Files.exists(Paths.get(customFileUtils.getDataFilePath())));
        } catch (Exception e) {
            assertTrue(false);
        }
    }

    @Test
    void testWriteDataFileWithString_MultipleInsertsDoesNotAppend() {
        DataFileUtils customFileUtils = new DataFileUtils(TEST_DIR_NAME, TEST_FILE_NAME);
        Member member1 = new Member("John", "Doe", "001", 180, 75.5f);
        Member member2 = new Member("Jane", "Smith", "002", 165, 60.0f);
        // Insert first member
        customFileUtils.writeDataFileWithString(member1.toString());

        // Insert second member
        customFileUtils.writeDataFileWithString(member2.toString());

        String content = customFileUtils.extractFileContentIntoString();
        assertNotNull(content);
        assertFalse(content.contains("John,Doe,001,180,75.50"));
        assertTrue(content.contains("Jane,Smith,002,165,60.0"));
        
        // Should have 2 lines (plus final newline)
        String[] lines = content.trim().split("\n");
        assertEquals(1, lines.length);
    }

    @Test
    void testWriteDataFileWithString_WithBoundaryValues() {
        DataFileUtils customFileUtils = new DataFileUtils(TEST_DIR_NAME, TEST_FILE_NAME);
        Member member = new Member("Test", "User", "999", 1, 0.1f);
        // Test with minimum valid values (just above 0)
        customFileUtils.writeDataFileWithString(member.toString());

        String content = customFileUtils.extractFileContentIntoString();
        assertTrue(content.contains("Test,User,999,1,0.1"));
    }

     private void deleteTestDirectory(String path) {
        Path directoryToDelete = Paths.get(path);
        if (Files.exists(directoryToDelete)) {
            try {
                Files.walk(directoryToDelete)
                        .sorted(Comparator.reverseOrder())
                        .map(Path::toFile)
                        .forEach(File::delete);
                Files.delete(directoryToDelete);
                }
            catch (IOException e) {
            }
        }
    }
}

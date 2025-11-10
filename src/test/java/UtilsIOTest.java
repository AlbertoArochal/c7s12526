import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Locale;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


/**
 *
 * @author ioc
 */
public class UtilsIOTest {

    private final static String MESSAGE_ASK_ANYTHING = "Introdueixi alguna cosa";
    private final static String MESSAGE_ERROR = "Error en la entrada";
    private final static String MESSAGE_TEST_INPUT = "This message tests the input";
    private final static float FLOAT_TEST_INPUT = 6.3f;
    private final static int INT_TEST_INPUT = 6;   

    public UtilsIOTest() {
    } 

    @BeforeAll
    public static void setUpClass() {
        Locale.setDefault(Locale.US);
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    @BeforeEach
    public void setUp() {
        // Configura un InputStream vacío por defecto
        provideInput("");
    }

    private void provideInput(String data) {
        ByteArrayInputStream testIn = new ByteArrayInputStream(data.getBytes());
        System.setIn(testIn);
        // Recrea el Scanner si es necesario (si usas singleton)
    }  
        
    @AfterEach
    public void tearDown() {
        // Restore original System.out and System.in
        System.setOut(System.out);
        System.setIn(System.in);
    }
 

    /**
     * Test of showAnyMessage method, of class UtilsIO.
     */

    @Test
    public void testShowAnyMessage_ValidContent_DisplaysCorrectly() {
        ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStreamCaptor));
        UtilsIO io = new UtilsIO();
        io.showAnyMessage("Test Header", "Test Content");
        String output = outputStreamCaptor.toString();
        assertTrue(output.contains("Test Header"));
        assertTrue(output.contains("Test Content"));
    }

    @Test
    public void testShowAnyMessage_headerNull_NoException() {
        UtilsIO io = new UtilsIO();
            assertDoesNotThrow(() -> {
                io.showAnyMessage(null,"content");
        });
    }
    @Test
    public void testShowAnyMessage_headerEmpty_NoException() {
        UtilsIO io = new UtilsIO();
            assertDoesNotThrow(() -> {
                io.showAnyMessage("","content");
        });
    }
    @Test
    public void testShowAnyMessage_contentNull_NoException() {
        UtilsIO io = new UtilsIO();
            assertDoesNotThrow(() -> {
                io.showAnyMessage("header",null);
        });
    }
    @Test
    public void testShowAnyMessage_contentEmpty_NoException() {
        UtilsIO io = new UtilsIO();
            assertDoesNotThrow(() -> {
                io.showAnyMessage("header","");
        });
    }

    /**
     * Test of showMenu method, of class UtilsIO.
     */

    @Test
    public void testShowMenu_ValidContent_DisplaysWithCorrectHeader() {
        ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStreamCaptor));
        UtilsIO io = new UtilsIO();
        io.showMenu("Test Menu Content");
        String output = outputStreamCaptor.toString();
        assertTrue(output.contains("Test Menu Content"));
    }

    @Test
    public void testShowMenu_contentNull_NoException() {
        UtilsIO io = new UtilsIO();
            assertDoesNotThrow(() -> {
                io.showMenu(null);
        });
    }
    @Test
    public void testShowMenu_contentEmpty_NoException() {
        UtilsIO io = new UtilsIO();
            assertDoesNotThrow(() -> {
                io.showMenu("");
        });
    }

    @Test
    public void testShowMenu_contentNull_EmptoyOutput() {
        ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStreamCaptor));
        UtilsIO io = new UtilsIO();
        io.showMenu(null);
        assertTrue(outputStreamCaptor.toString().isEmpty());
    }
    
    @Test
    public void testShowMenu_contentEmpty_EmptoyOutput() {
        ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStreamCaptor));
        UtilsIO io = new UtilsIO();
        io.showMenu("");
        assertTrue(outputStreamCaptor.toString().isEmpty());
    }
    
    /**
     * Test of showError method, of class UtilsIO.
     */

    @Test
    public void testShowError_ValidContent_DisplaysWithErrorHeader() {
        ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStreamCaptor));
        UtilsIO io = new UtilsIO();
        io.showError("Test Error Message");
        String output = outputStreamCaptor.toString();
        assertTrue(output.contains("Test Error Message"));
    }

    @Test
    public void testShowError_contentNull_NoException() {
        UtilsIO io = new UtilsIO();
            assertDoesNotThrow(() -> {
                io.showError(null);
        });
    }
    @Test
    public void testShowError_contentEmpty_NoException() {
        UtilsIO io = new UtilsIO();
            assertDoesNotThrow(() -> {
                io.showError("");
        });
    }

    @Test
    public void testShowError_contentNull_EmptoyOutput() {
        ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStreamCaptor));
        UtilsIO io = new UtilsIO();
        io.showError(null);
        assertTrue(outputStreamCaptor.toString().isEmpty());
    }
    
    @Test
    public void testShowError_contentEmpty_EmptoyOutput() {
        ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStreamCaptor));
        UtilsIO io = new UtilsIO();
        io.showError("");
        assertTrue(outputStreamCaptor.toString().isEmpty());
    }
    
    /**
     * Test of showInfo method, of class UtilsIO.
     */

    @Test
    public void testShowInfo_ValidContent_DisplaysWithInfoHeader() {
        ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStreamCaptor));
        UtilsIO io = new UtilsIO();
        io.showInfo("Test Info Message");
        String output = outputStreamCaptor.toString();
        assertTrue(output.contains("Test Info Message"));
    }  

    @Test
    public void testShowInfo_contentNull_NoException() {
        UtilsIO io = new UtilsIO();
            assertDoesNotThrow(() -> {
                io.showInfo(null);
        });
    }
    @Test
    public void testShowInfo_contentEmpty_NoException() {
        UtilsIO io = new UtilsIO();
            assertDoesNotThrow(() -> {
                io.showInfo("");
        });
    }

    @Test
    public void testShowInfo_contentNull_EmptoyOutput() {
        ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStreamCaptor));
        UtilsIO io = new UtilsIO();
        io.showInfo(null);
        assertTrue(outputStreamCaptor.toString().isEmpty());
    }
    
    @Test
    public void testShowInfo_contentEmpty_EmptoyOutput() {
        ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStreamCaptor));
        UtilsIO io = new UtilsIO();
        io.showInfo("");
        assertTrue(outputStreamCaptor.toString().isEmpty());
    }
    
    /**
     * Test of askForAnyString method, of class UtilsIO.
     */
    @Test
    public void testAskForAnyStringOK() {
        provideInput(MESSAGE_TEST_INPUT);
        UtilsIO io = new UtilsIO();
        String result = io.askForAnyString(MESSAGE_ASK_ANYTHING);
        assertEquals(MESSAGE_TEST_INPUT, result);
    }

    /**
     * Test of askForString method, of class UtilsIO.
     */
    @Test
    public void testAskForNonEmptyStringOK() {
        provideInput(MESSAGE_TEST_INPUT);
        UtilsIO io = new UtilsIO();
        String result = io.askForNotEmptyString(MESSAGE_ASK_ANYTHING, MESSAGE_ERROR);
        assertEquals(MESSAGE_TEST_INPUT, result);
    }

    @Test
    public void testAskForNotEmptyStringNotOKIfEmpty() {
        provideInput("\n" + MESSAGE_TEST_INPUT);
        UtilsIO io = new UtilsIO();
        String result = io.askForNotEmptyString(MESSAGE_ASK_ANYTHING, MESSAGE_ERROR);
        assertEquals(MESSAGE_TEST_INPUT, result);
    }

    @Test
    public void testAskForAnyStringOKIfMessageNull() {
        provideInput(MESSAGE_TEST_INPUT);
        UtilsIO io = new UtilsIO();
        String result = io.askForAnyString(null);
        assertEquals(MESSAGE_TEST_INPUT, result);
    }
    @Test
    public void testAskForNotEmptyStringOKIfMessageNull() {
        provideInput("\n" + MESSAGE_TEST_INPUT);
        UtilsIO io = new UtilsIO();
        String result = io.askForNotEmptyString(null, MESSAGE_ERROR);
        assertEquals(MESSAGE_TEST_INPUT, result);
    }

    @Test
    public void testAskForAnyStringOKIfMessageEmpty() {
        provideInput(MESSAGE_TEST_INPUT);
        UtilsIO io = new UtilsIO();
        String result = io.askForAnyString("");
        assertEquals(MESSAGE_TEST_INPUT, result);
    }

    @Test
    public void testAskForNotEmptyStringOKIfMessageEmpty() {
        provideInput("\n" + MESSAGE_TEST_INPUT);
        UtilsIO io = new UtilsIO();
        String result = io.askForNotEmptyString("", MESSAGE_ERROR);
        assertEquals(MESSAGE_TEST_INPUT, result);
    }

    @Test
    public void testAskForNotEmptyStringOKIfErrorMessageNull() {
        provideInput("\n" + MESSAGE_TEST_INPUT);
        UtilsIO io = new UtilsIO();
        String result = io.askForNotEmptyString(MESSAGE_ASK_ANYTHING, null);
        assertEquals(MESSAGE_TEST_INPUT, result);
    }

    @Test
    public void testAskForNotEmptyStringOKIfErrorMessageEmpty() {
        provideInput("\n" + MESSAGE_TEST_INPUT);
        UtilsIO io = new UtilsIO();
        String result = io.askForNotEmptyString(MESSAGE_ASK_ANYTHING, "");
        assertEquals(MESSAGE_TEST_INPUT, result);
    }
    /**
     * Test of askForInteger method, of class UtilsIO.
     */
    @Test
    public void testAskForIntegerOK() {
        provideInput(String.valueOf(INT_TEST_INPUT)+"\n");
        UtilsIO io = new UtilsIO();
        int result = io.askForInteger(MESSAGE_ASK_ANYTHING, MESSAGE_ERROR);
        assertEquals(INT_TEST_INPUT, result);
    }
    
    @Test
    public void testAskForIntegerNotOKIfString() {
        provideInput(MESSAGE_TEST_INPUT + "\n" + String.valueOf(INT_TEST_INPUT)+"\n");
        UtilsIO io = new UtilsIO();
        int result = io.askForInteger(MESSAGE_ASK_ANYTHING, MESSAGE_ERROR);
        assertEquals(INT_TEST_INPUT, result);
    }
 
    @Test
    public void testAskForIntegerNotOKIfFloat() {
        provideInput(FLOAT_TEST_INPUT + "\n" + String.valueOf(INT_TEST_INPUT)+"\n");
        UtilsIO io = new UtilsIO();
        int result = io.askForInteger(MESSAGE_ASK_ANYTHING, MESSAGE_ERROR);
        assertEquals(INT_TEST_INPUT, result);
    }

    @Test
    public void testAskForIntegerOKIfMessageNull() {
        provideInput(String.valueOf(INT_TEST_INPUT)+"\n");
        UtilsIO io = new UtilsIO();
        int result = io.askForInteger(null, MESSAGE_ERROR);
        assertEquals(INT_TEST_INPUT, result);
    }

    @Test
    public void testAskForIntegerOKIfMessageEmpty() {
        provideInput(String.valueOf(INT_TEST_INPUT)+"\n");
        UtilsIO io = new UtilsIO();
        int result = io.askForInteger("", MESSAGE_ERROR);
        assertEquals(INT_TEST_INPUT, result);
    }

    @Test
    public void testAskForIntegerOKIfErrorMessageNull() {
        provideInput(String.valueOf(INT_TEST_INPUT)+"\n");
        UtilsIO io = new UtilsIO();
        int result = io.askForInteger(MESSAGE_ASK_ANYTHING, null);
        assertEquals(INT_TEST_INPUT, result);
    }

    @Test
    public void testAskForIntegerOKIfErrorMessageEmpty() {
        provideInput(String.valueOf(INT_TEST_INPUT)+"\n");
        UtilsIO io = new UtilsIO();
        int result = io.askForInteger(MESSAGE_ASK_ANYTHING, "");
        assertEquals(INT_TEST_INPUT, result);
    }

    /**
     * Test of askForFloat method, of class UtilsIO.
     */
    @Test
    public void testAskForFloatOK() {
        provideInput(String.valueOf(FLOAT_TEST_INPUT)+"\n");
        UtilsIO io = new UtilsIO();
        float result = io.askForFloat(MESSAGE_ASK_ANYTHING, MESSAGE_ERROR);
        assertEquals(FLOAT_TEST_INPUT, result);
    }

    @Test
    public void testAskForFloatNotOkIfString() {
        provideInput(MESSAGE_TEST_INPUT + "\n" + String.valueOf(FLOAT_TEST_INPUT)+"\n");
        UtilsIO io = new UtilsIO();
        float result = io.askForFloat(MESSAGE_ASK_ANYTHING, MESSAGE_ERROR);
        assertEquals(FLOAT_TEST_INPUT, result);
    }

    @Test
    public void testAskForFloat_MessageNull_UsesDefault() {
        provideInput(String.valueOf(FLOAT_TEST_INPUT)+"\n");
        UtilsIO io = new UtilsIO();
        float result = io.askForFloat(null, MESSAGE_ERROR);
        assertEquals(FLOAT_TEST_INPUT, result);
    }

    @Test
    public void testAskForFloat_MessageEmpty_UsesDefault() {
        provideInput(String.valueOf(FLOAT_TEST_INPUT)+"\n");
        UtilsIO io = new UtilsIO();
        float result = io.askForFloat("", MESSAGE_ERROR);
        assertEquals(FLOAT_TEST_INPUT, result);
    }

    @Test
    public void testAskForFloat_ErrorMessageNull_UsesDefault() {
        provideInput(MESSAGE_TEST_INPUT + "\n" + String.valueOf(FLOAT_TEST_INPUT)+"\n");
        UtilsIO io = new UtilsIO();
        float result = io.askForFloat(MESSAGE_ASK_ANYTHING, null);
        assertEquals(FLOAT_TEST_INPUT, result);
    }

    @Test
    public void testAskForFloat_ErrorMessageEmpty_UsesDefault() {
        provideInput(MESSAGE_TEST_INPUT + "\n" + String.valueOf(FLOAT_TEST_INPUT)+"\n");
        UtilsIO io = new UtilsIO();
        float result = io.askForFloat(MESSAGE_ASK_ANYTHING, "");
        assertEquals(FLOAT_TEST_INPUT, result);
    }

    @Test
    public void testAskForFloat_AcceptsInteger_ConvertsToFloat() {
        provideInput(String.valueOf(INT_TEST_INPUT)+"\n");
        UtilsIO io = new UtilsIO();
        float result = io.askForFloat(MESSAGE_ASK_ANYTHING, MESSAGE_ERROR);
        assertEquals((float)INT_TEST_INPUT, result);
    }

    /**
     * Test of showMembers method, of class UtilsIO.
     */

    @Test
    public void testshowMembers_listNull_NoException() {
        UtilsIO io = new UtilsIO();
            assertDoesNotThrow(() -> {
                io.showMembers(null);
        });
    }

    @Test
    public void testshowMembers_listEmpty_NoException() {
        UtilsIO io = new UtilsIO();
            assertDoesNotThrow(() -> {
                io.showMembers("");
        });
    }

    @Test
    public void testshowMembers_listWithoutData_NoException() {
        UtilsIO io = new UtilsIO();
            assertDoesNotThrow(() -> {
                io.showMembers("This is a random String without data");
        });
    }

    @Test
    public void testshowMembers_listWithoutIncorrectColumns_NoException() {
        UtilsIO io = new UtilsIO();
            assertDoesNotThrow(() -> {
                io.showMembers("DateTime1,Supermarket1,City1,1,1\nDateTime2,Supermarket2,City2,1,1\nDateTime3,Supermarket3,City3,1,1\nDateTime4,Supermarket4,1\n");
        });
    }

    @Test
    public void testshowMembers_IncorrectFloatFormat_NoException() {
        UtilsIO io = new UtilsIO();
            assertDoesNotThrow(() -> {
                io.showMembers("DateTime1,Supermarket1,City1,text_instead_of_float,1\nDateTime2,Supermarket2,City2,1,1\nDateTime3,Supermarket3,City3,1,1\nDateTime4,Supermarket4,1,1\n");
        });
    }

    @Test
    public void testShowMembers_ValidData_DisplaysCorrectly() {
        ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStreamCaptor));
        UtilsIO io = new UtilsIO();
        String validData = "John,Doe,12345678A,180,75.5,2025-01-01,2026-01-01\nJane,Smith,87654321B,165,65.2,2025-01-01,2026-01-01";
        io.showMembers(validData);
        String output = outputStreamCaptor.toString();
        assertTrue(output.contains("John"));
        assertTrue(output.contains("Jane"));
        assertTrue(output.contains("180"));
        assertTrue(output.contains("75.50"));
    }

    @Test
    public void testShowMembers_InvalidIntegerFormat_SkipsLine() {
        ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStreamCaptor));
        UtilsIO io = new UtilsIO();
        String mixedData = "John,Doe,12345678A,invalid_height,87.4,2025-01-01,2026-01-01\nJane,Smith,87654321B,165,65.2,2025-01-01,2026-01-01";
        io.showMembers(mixedData);
        String output = outputStreamCaptor.toString();
        assertTrue(output.contains("Jane")); // Valid line should appear
        assertTrue(!output.contains("John")); // Invalid line should be skipped
    }

    @Test
    public void testShowMembers_InvalidFloatFormat_SkipsLine() {
        ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStreamCaptor));
        UtilsIO io = new UtilsIO();
        String mixedData = "John,Doe,12345678A,187,invalid_weight,2025-01-01,2026-01-01\nJane,Smith,87654321B,165,65.2,2025-01-01,2026-01-01";
        io.showMembers(mixedData);
        String output = outputStreamCaptor.toString();
        assertTrue(output.contains("Jane")); // Valid line should appear
        assertTrue(!output.contains("John")); // Invalid line should be skipped
    }

    @Test
    public void testShowMembers_MixedValidInvalidData_ShowsOnlyValid() {
        ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStreamCaptor));
        UtilsIO io = new UtilsIO();
        String mixedData = "John,Doe,12345678A,180,75.5,2025-01-01,2026-01-01\n" +
                          "InvalidDataWithoutCommas\n" +
                          "Jane,Smith,87654321B,165,65.2,2025-01-01,2026-01-01\n" +
                          "Bob,Johnson,11111111C,invalid_height,80.0\n" +
                          "Alice,Brown,22222222D,170,60.5,2025-01-01,2026-01-01";
        io.showMembers(mixedData);
        String output = outputStreamCaptor.toString();
        assertTrue(output.contains("John"));
        assertTrue(output.contains("Jane"));
        assertTrue(output.contains("Alice"));
        assertTrue(!output.contains("Bob")); // Should be skipped due to invalid height
    }
}
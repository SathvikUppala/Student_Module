package StudentNames;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class StudentTest {

    private final PrintStream originalOut = System.out;
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();

    @BeforeEach
    void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void restoreStreams() {
        System.setOut(originalOut);
        outContent.reset();
    }

    @Test
    void testConstructorAndGetters() {
        
        StudentData s = new StudentData(101, "Alice");
        assertEquals(101, s.getStudentId(), "studentId should be 101");
        assertEquals("Alice", s.getStudentName(), "studentName should be Alice");
    }

    @Test
    void testDisplayStudentPrintsCorrectly() {
        
    	StudentData s = new StudentData(202, "Bob");
        s.displayStudent();
        String expected = "ID: 202, Name: Bob";
        String actual = outContent.toString().trim();
        assertTrue(actual.contains(expected),
            () -> "displayStudent output should contain \"" + expected + "\" but was: \"" + actual + "\"");
    }

    @Test
    void testMultipleInstances() {
    	StudentData s1 = new StudentData(1, "X");
    	StudentData s2 = new StudentData(2, "Y");
        assertNotEquals(s1.getStudentId(), s2.getStudentId(), "IDs should be different");
        assertNotEquals(s1.getStudentName(), s2.getStudentName(), "Names should be different");
    }
}

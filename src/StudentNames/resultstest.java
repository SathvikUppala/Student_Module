package StudentNames;

import static org.junit.Assert.*;
import org.junit.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class resultstest {

    @Test
    public void testCalculateGrade_APlus() {
        results result = new results();
        assertEquals("A+", result.calculateGrade(95));
    }

    @Test
    public void testCalculateGrade_A() {
    	results result = new results();
        assertEquals("A", result.calculateGrade(80));
    }

    @Test
    public void testCalculateGrade_B() {
    	results result = new results();
        assertEquals("B", result.calculateGrade(65));
    }

    @Test
    public void testCalculateGrade_C() {
    	results result = new results();
        assertEquals("C", result.calculateGrade(55));
    }

    @Test
    public void testCalculateGrade_Fail() {
    	results result = new results();
        assertEquals("Fail", result.calculateGrade(45));
    }

    @Test
    public void testDisplayResult_GradeCheck() {
        StudentData student = new StudentData(101, "Neha");
        MarksModule marks = new MarksModule(80, 90, 70);
        results result = new results();
        assertEquals("A", result.calculateGrade(marks.averageMarks()));
    }

    @Test
    public void testDisplayResult_OutputCheck() {
        StudentData student = new StudentData(101, "Neha");
        MarksModule marks = new MarksModule(80, 90, 70);
        results result = new results();

        // Capture console output
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(output));

        // Call method
        result.displayResult(student, marks);

        // Restore output
        System.setOut(originalOut);

        // Expected output
        double avg = marks.averageMarks();
        String grade = result.calculateGrade(avg);
        String expectedOutput = "\n--- Final Result ---" + System.lineSeparator()
                + "ID: 101, Name: Neha" + System.lineSeparator()
                + "Marks → Math:80, Science:90, English:70" + System.lineSeparator()
                + "Average: " + avg + ", Grade: " + grade + System.lineSeparator();

        assertEquals(expectedOutput, output.toString());
    }
}

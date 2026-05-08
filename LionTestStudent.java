/*
 * Class: CMSC203 32608
 * Instructor: Farnaz Eivazi
 * Description: JUnit tests for the Lion class.
 * Due: 05/8/2026
 * Platform/compiler: Esclipse
 * I pledge that I have completed the programming  
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Ashley Dewitt
*/
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LionTestStudent {

	private Lion lion;
	
	// This  captures anything printed to System.out.
    // Needed because makeSound() and move() PRINT instead of returning strings.
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUp() {
    	//Creates a instance to test with
        lion = new Lion("Simba", 5, "Panthera leo", "Golden", "images/lion.png");
        
     // Redirect System.out so printed output goes into outputStream.
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    public void tearDown() {
    	// Restore the real System.out so other tests programs behave normally.
        System.setOut(originalOut);
        //Clear the captured output so each test starts fresh.
        outputStream.reset();
    }

    @Test
    public void testGetName() {
        assertEquals("Simba", lion.getName());
    }

    @Test
    public void testGetAge() {
        assertEquals(5, lion.getAge());
    }

    @Test
    public void testGetSpecies() {
        assertEquals("Panthera leo", lion.getSpecies());
    }

    @Test
    public void testGetColor() {
        assertEquals("Golden", lion.getColor());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/lion.png", lion.getImagePath());
    }

    @Test
    public void testToString() {
        String expected =
            "Lion [Name: Simba, Age: 5, Species: Panthera leo, Color: Golden]";
        assertEquals(expected, lion.toString());
    }

    @Test
    public void testMakeSound() {
    	//Calls the method (it prints Roars)
        lion.makeSound();
        
        //Checks that the printed output contains the excepted word
        assertTrue(outputStream.toString().contains("Roars"));
    }

    @Test
    public void testMove() {
    	//Calls the method (it prints runs swiftly)
        lion.move();
      //Checks that the printed output contains the excepted word
        assertTrue(outputStream.toString().contains("Runs swiftly."));
    }

}

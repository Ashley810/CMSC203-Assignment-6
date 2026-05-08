/*
 * Class: CMSC203 32608
 * Instructor: Farnaz Eivazi
 * Description: JUnit tests for the Bird class.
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

class BirdTestStudent {

	private Bird bird;
	
	// This captures anything printed to System.out.
	// Used to capture printed output from makeSound() and move().
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUp() {
    	//Sets up the bird instance to test
        bird = new Bird("Sparrow", 2, "Aves", "Blue", "images/bird.png");
        
        // Redirect System.out so I can test printed output.
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    public void tearDown() {
    	// Restore normal System.out
        System.setOut(originalOut);
        
        //Clear captured output.
        outputStream.reset();
    }

    @Test
    public void testGetName() {
        assertEquals("Sparrow", bird.getName());
    }

    @Test
    public void testGetAge() {
        assertEquals(2, bird.getAge());
    }

    @Test
    public void testGetSpecies() {
        assertEquals("Aves", bird.getSpecies());
    }

    @Test
    public void testGetColor() {
        assertEquals("Blue", bird.getColor());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/bird.png", bird.getImagePath());
    }

    @Test
    public void testToString() {
        String expected = "Bird [Name: Sparrow, Age: 2, Species: Aves, Color: Blue]";
        assertEquals(expected, bird.toString());
    }

    @Test
    public void testMakeSound() {
    	//Calls the method (it prints chrip)
        bird.makeSound();
      //Checks that the printed output contains the excepted word
        assertTrue(outputStream.toString().contains("Chirp"));
    }

    @Test
    public void testMove() {
    	//Calls the method (it prints flies around)
        bird.move();
      //Checks that the printed output contains the excepted word
        assertTrue(outputStream.toString().contains("Flies around."));
    }

}

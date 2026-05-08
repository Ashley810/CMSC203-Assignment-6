/*
 * Class: CMSC203 32608
 * Instructor: Farnaz Eivazi
 * Description: JUnit tests for the Acrobatic class.
 * Due: 05/8/2026
 * Platform/compiler: Esclipse
 * I pledge that I have completed the programming  
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Ashley Dewitt
*/
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AcrobaticTestStudent {

	private Acrobatic acrobat;

    @BeforeEach
    public void setUp() {
        acrobat = new Acrobatic("Bella", 22, 3, "Trapeze Artist", "images/acrobatic.png");
    }

    @Test
    public void testGetName() {
        assertEquals("Bella", acrobat.getName());
    }

    @Test
    public void testGetAge() {
        assertEquals(22, acrobat.getAge());
    }

    @Test
    public void testGetYearsWorked() {
        assertEquals(3, acrobat.getYearsWorked());
    }

    @Test
    public void testGetJob() {
        assertEquals("Trapeze Artist", acrobat.getJob());
    }

    @Test
    public void testGetImagePath() {
    	//Tests if the image path string is correctly stored.
        assertEquals("images/acrobatic.png", acrobat.getImagePath());
    }

    @Test
    public void testToString() {
    	//Testing to see if the toString gives the correct output.
        String expected =
            "Acrobatic - Name: Bella, Age: 22, Job: Trapeze Artist, Years Worked: 3";

        assertEquals(expected, acrobat.toString());
    }

}

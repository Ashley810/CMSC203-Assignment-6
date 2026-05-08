/*
 * Class: CMSC203 32608
 * Instructor: Farnaz Eivazi
 * Description: JUnit tests for the Clerk class.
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

class ClerkTestStudent {

	private Clerk clerk;

    @BeforeEach
    public void setUp() {
        clerk = new Clerk("Alice", 30, 5, "Ticket Clerk", "images/clerk.png");
    }

    @Test
    public void testGetName() {
        assertEquals("Alice", clerk.getName());
    }

    @Test
    public void testGetAge() {
        assertEquals(30, clerk.getAge());
    }

    @Test
    public void testGetYearsWorked() {
        assertEquals(5, clerk.getYearsWorked());
    }

    @Test
    public void testGetJob() {
        assertEquals("Ticket Clerk", clerk.getJob());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/clerk.png", clerk.getImagePath());
    }

    @Test
    public void testToString() {
        String expected =
            "Clerk - Name: Alice, Age: 30, Job: Ticket Clerk, Years Worked: 5";

        assertEquals(expected, clerk.toString());
    }

}

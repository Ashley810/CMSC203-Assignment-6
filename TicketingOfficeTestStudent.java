/*
 * Class: CMSC203 32608
 * Instructor: Farnaz Eivazi
 * Description: JUnit tests for the TicketingOffice class.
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

class TicketingOfficeTestStudent {

	private TicketingOffice office;

    @BeforeEach
    public void setUp() {
        office = new TicketingOffice("Yellow", 50.0, 30.0, "images/ticket.png");
    }
    
    @Test
    public void testConstructorAndGetters() {
        // Create a TicketingOffice using the same values as setUp()
        TicketingOffice t = new TicketingOffice("Yellow", 50.0, 30.0, "images/ticket.png");

        // Making sure the constructor stored the color correctly
        assertEquals("Yellow", t.getColor());

        // Checking the length value
        assertEquals(50.0, t.getLength(), 0.001);

        // Checking the width value
        assertEquals(30.0, t.getWidth(), 0.001);

        // Building type should default to 'Ticketing Office'
        assertEquals("Ticketing Office", t.getBuildingType());

        // Making sure the image path was stored correctly
        assertEquals("images/ticket.png", t.getImagePath());
    }

    @Test
    public void testSetColor() {
        office.setColor("Green");
        assertEquals("Green", office.getColor());
    }

    @Test
    public void testSetSize() {
        office.setSize(65.5, 45.5);
        assertEquals(65.5, office.getLength(), 0.001);
        assertEquals(45.5, office.getWidth(), 0.001);
    }

    @Test
    public void testSetBuildingType() {
        office.setBuildingType("Main Ticket Booth");
        assertEquals("Main Ticket Booth", office.getBuildingType());
    }

    @Test
    public void testToString() {
		String expected = "\nBuilding Type: Ticketing Office \n" +
		        "Color: Yellow \n" +
		        "Size: 50.0 x 30.0\n";

		assertEquals(expected, office.toString());

	}
}

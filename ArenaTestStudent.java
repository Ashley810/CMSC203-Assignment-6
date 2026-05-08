/*
 * Class: CMSC203 32608
 * Instructor: Farnaz Eivazi
 * Description: JUnit tests for the Arena class.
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

class ArenaTestStudent {
	private Arena arena;

	@BeforeEach
	public void setUp(){
		arena = new Arena("Red", 120.5, 80.0, "images/arena.png");
	}

	@Test
    public void testGetColor() {
        assertEquals("Red", arena.getColor());
    }

	@Test
    public void testGetLength() {
        assertEquals(120.5, arena.getLength(), 0.001);
    }

    @Test
    public void testGetWidth() {
        assertEquals(80.0, arena.getWidth(), 0.001);
    }

    @Test
    public void testGetBuildingType() {
        assertEquals("Arena", arena.getBuildingType());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/arena.png", arena.getImagePath());
    }

    @Test
    public void testSetColor() {
        arena.setColor("Blue");
        assertEquals("Blue", arena.getColor());
    }

    @Test
    public void testSetSize() {
        arena.setSize(150.0, 100.0);
        assertEquals(150.0, arena.getLength(), 0.001);
        assertEquals(100.0, arena.getWidth(), 0.001);
    }

    @Test
    public void testSetBuildingType() {
        arena.setBuildingType("Main Arena");
        assertEquals("Main Arena", arena.getBuildingType());
    }

	@Test
	public void testToString() {
		String expected = "\nBuilding Type: Arena \n" + "Color: Red \n" + "Size: 120.5 x 80.0\n";

		assertEquals(expected, arena.toString());
	}
}

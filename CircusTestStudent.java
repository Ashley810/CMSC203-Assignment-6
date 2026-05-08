/*
 * Class: CMSC203 32608
 * Instructor: Farnaz Eivazi
 * Description: JUnit tests for the Circus class.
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
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class CircusTestStudent {
	
	private Circus circus;
    
	// This captures anything printed to System.out.
    //Used to capture printed output from search and display methods.
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

	@BeforeEach
	void setUp(){
		// Creates a new circus before each test
		circus = new Circus();
		
		// Redirect System.out so I can test printed output.
        System.setOut(new PrintStream(outputStream));
	}

	@AfterEach
	void tearDown() {
		// Restore normal System.out
		System.setOut(originalOut);
		//Clear captured output.
        outputStream.reset();
	}

	public void testConstructorInitializesLists() {
	    // When I create a new Circus, all lists should start empty.
	    Circus c = new Circus();

	    // Checking that the animals list is empty right after construction.
	    assertTrue(c.getAnimals().isEmpty());

	    // Checking that the persons list is empty.
	    assertTrue(c.getPersons().isEmpty());

	    // Checking that the buildings list is empty.
	    assertTrue(c.getBuildings().isEmpty());
	}
	
	
	@Test
    public void testAddAnimal() {
		// Create a dog and add it to the circus.
        Animal dog = new Dog("Buddy", 3, "Canine", "Brown", "images/dog.png");
        circus.addAnimal(dog);
        
        //Make sure the animal list updated correctly.
        assertEquals(1, circus.getAnimals().size());
        assertEquals("Buddy", circus.getAnimals().get(0).getName());
    }
	
	@Test
    public void testSortAnimalsByAge() {
		// Add animals with different ages.
        circus.addAnimal(new Dog("Oldie", 10, "Dog", "Grey", ""));
        circus.addAnimal(new Dog("Puppy", 1, "Dog", "Gold", ""));
        
        // Call the selection sort method.
        circus.sortAnimalsByAge();

        //After sorting, the youngest should be first.
        List<Animal> animals = circus.getAnimals();
        assertTrue(animals.get(0).getAge() < animals.get(1).getAge());
    }
	
	@Test
    public void testSortAnimalsByName() {
        circus.addAnimal(new Dog("Zebra", 5, "Dog", "White", ""));
        circus.addAnimal(new Dog("Alpha", 2, "Dog", "Black", ""));

        circus.sortAnimalsByName();

        //Alphabetically, "Alpha" should come before "Zebra".
        assertEquals("Alpha", circus.getAnimals().get(0).getName());
    }
	
	@Test
    public void testSearchAnimalByNameFound() {
        circus.addAnimal(new Dog("Rex", 4, "Dog", "Tan", ""));
        
        //This prints "Animal found: ..."
        circus.searchAnimalByName("Rex");
        
        //Check the captured output for the success message.
        String output = outputStream.toString();
        assertTrue(output.contains("Animal found"));
    }
	
	@Test
    public void testSearchAnimalByNameNotFound() {
        circus.searchAnimalByName("InvisibleDog");
        
        //Should print the not found message.
        String output = outputStream.toString();
        assertTrue(output.contains("No animal found"));
    }
	
	@Test
    public void testDisplayAllAnimals() {
        circus.addAnimal(new Dog("Dobby", 3, "Hound", "Brown", ""));
        
        //This prints the animal's toString().
        circus.displayAllAnimals();
        
        String output = outputStream.toString();
        assertTrue(output.contains("Dobby"));
    }

}

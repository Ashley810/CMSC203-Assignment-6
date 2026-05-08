/*
 * Class: CMSC203 32608
 * Instructor: Farnaz Eivazi
 * Description: Represents the central management class for Bob's Circus.
 * It handles the storage, sorting, and searching of Animals, Persons, and Buildings.
 * Due: 05/8/2026
 * Platform/compiler: Esclipse
 * I pledge that I have completed the programming  
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Ashley Dewitt
*/
import java.util.ArrayList;
import java.util.List;


public class Circus {
    private List<Animal> animals;
    private List<Person> persons;
    private List<Building> buildings;
    
    /**
     * Default constructor that initializes empty ArrayLists for animals, persons, and buildings.
     */
    public Circus() {
        animals = new ArrayList<>();
        persons = new ArrayList<>();
        buildings = new ArrayList<>();
    }

    /**
     * Adds a Building to the circus.
     * @param building  The building to add.
     */
    public void addBuilding(Building building) {
    	buildings.add(building);
    }

    /**
     * Prints all buildings in the list using their toString methods.
     */
    public void displayAllBuildings() {
    	for (Building b: buildings) {
    		System.out.println(b.toString());
    	}
    }

    /**
     * Adds a Person to the circus.
     * @param person The person to add.
     */
    public void addPerson(Person person) {
    	persons.add(person);
    }

    /**
     * Displays all persons in the circus.
     * Prints each person's toString() output.
     */
    public void displayAllPersons() {
    	for (Person p : persons) {
    		System.out.println(p.toString());
    	}
    }

    /**
     * Adds an Animal to the circus.
     * @param animal The animal to add.
     */
    public void addAnimal(Animal animal) {
    	animals.add(animal); 
    }

    /**
     * Displays all animals in the circus.
     * Uses each animal's toString() method to print its details.
     */
    public void displayAllAnimals() {
    	for (Animal a : animals) {
    		System.out.println(a.toString());
    	}
    }
    
    /**
     * Returns the list of animals.
     * @return List of Animal objects
     */
    public List<Animal> getAnimals() {
    	return animals;
    }
    
    /**
     * Returns the list of persons.
     * @return List of Person objects
     */
    public List<Person> getPersons() {
    	return persons;
    }
    
    /**
     * Returns the list of buildings.
     * @return List of Building objects
     */
    public List<Building> getBuildings() {
    	return buildings;
    }
   
    /**
     * Sorts the animal list by age using Selection Sort.
     * It finds the minimum age in the unsorted portion and swaps it to the front.
     */
    public void sortAnimalsByAge() {
    	// Outer loop goes through each position in the list
    	for (int i = 0; i < animals.size() - 1; i++) {
    		
    		int minIndex = i; // assume the current position has the smallest age
    		
    		// Inner loop looks for a smaller age in the rest of the list
    		for (int j = i + 1; j < animals.size(); j++) {
    			
    			// If I find an animal younger than the current minimum, update minIndex
    			if (animals.get(j).getAge() < animals.get(minIndex).getAge()) {
    				minIndex = j; // found a new smallest age
    			}
    		}
    		
    		// Swap the animal at i with the animal at minIndex
    		Animal temp = animals.get(i); // store the current animal temporarily
    		animals.set(i, animals.get(minIndex)); // move the smallest animal into position i
    		animals.set(minIndex, temp); // put the original animal into the old minIndex spot
    	}
    }
    
    /**
     * Sorts the animalsalphabetically by name using selection sort.
     * uses compareToIgnoreCase so uppercase/lowercase doesn't matter
     */
    public void sortAnimalsByName() {
    	// Outer loop moves through each index of the list
    	for (int i = 0; i < animals.size() - 1; i++) {
    		
    		int minIndex = i; // assume the current name is alphabetically smallest
    		
    		// Inner loop checks the rest of the list for a smaller name
    		for (int j = i + 1; j < animals.size(); j++) {
    			
    			// If I find a name that comes before the current minimum, update minIndex
    			if (animals.get(j).getName().compareToIgnoreCase(animals.get(minIndex).getName()) < 0) {
    				minIndex = j;  // found a new alphabetically earlier name
    			}
    		}
    		// Swap the animals at i and minIndex
    		Animal temp = animals.get(i); // save the current animal
    		animals.set(i,  animals.get(minIndex)); // move the alphabetically smallest here
    		animals.set(minIndex, temp); // put the old animal in the other spot
    	}
    }
    
    /**
     * Searches for an animal by name and prints the result.
     * @param name The name to look for
     */
    public void searchAnimalByName(String name) {
    	boolean found = false; // keeps track of whether I found a match
    	
    	// Loop through every animal in the list
    	for (Animal a : animals) {
    		// equalsIgnoreCase lets the user type the name in any capitalization
    		if(a.getName().equalsIgnoreCase(name)) {
    			
    			// Print the animal's details using its toString()
    			System.out.println("Animal found: " + a.toString());
    			found = true; // mark that I found a match
    		}
    	}
    	
    	// If I never found a match, print a message
    	if (!found) {
    		System.out.println("No animal found with the name: " + name);
    	}
    }
    
}

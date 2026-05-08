/*
 * Class: CMSC203 32608
 * Instructor: Farnaz Eivazi
 * Description: Represents a Bird animal in the circus.
 * Implements the Animal interface to provide sounds and movements.
 * Due: 05/8/2026
 * Platform/compiler: Esclipse
 * I pledge that I have completed the programming  
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Ashley Dewitt
*/

public class Bird implements Animal {
	//instance variables
    private String name;
    private int age;
    private String species;
    private String color;
    private String imagePath;

    /**
     * Constructs a new Bird instance.
     * * @param name  The name of the bird.
     * @param age  The age of the bird.
     * @param species The species of the bird.
     * @param color The color of the bird's feathers.
     * @param imagePath The file path for the bird's image.
     */
    public Bird(String name, int age, String species, String color, String imagePath) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
        this.imagePath = imagePath;
    }

    /** Outputs the bird's movement to the console. */
    @Override
	public void move() {
    	System.out.println("Flies around.\n");
    }
    
    /** Outputs the bird's signature sound to the console. */
    @Override
	public void makeSound() {
    	System.out.println("Chirp");
    }
	
    /** @return The name of the bird. */
    @Override
    public String getName() {
    	return name;
    }

    /** @return The age of the bird. */
    @Override
    public int getAge() {
    	return age;
    }
	
    /** @return The species of the bird. */
    public String getSpecies() {
    	return species;
    }
    
    /** @return The feather color. */
    public String getColor() {
    	return color;
    }
    
    /** @return The image file path. */
    public String getImagePath() {
    	return imagePath;
    }
    
    /**
     * Returns a string representing the bird's attributes.
     * * @return Formatted string with name, age, species, and color.
     */
	@Override
	public String toString() {
		return String.format("Bird [Name: %s, Age: %d, Species: %s, Color: %s]",
                name, age, species, color);
	}
	
}
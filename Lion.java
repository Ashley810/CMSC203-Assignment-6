/*
 * Class: CMSC203 32608
 * Instructor: Farnaz Eivazi
 * Description: Represents a Lion in the circus.
 * Due: 05/8/2026
 * Platform/compiler: Esclipse
 * I pledge that I have completed the programming  
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Ashley Dewitt
*/

public class Lion implements Animal {
	//instance variables
    private String name;
    private int age;
    private String species;
    private String color;
    private String imagePath;
    

    /**
     * Constructs a Lion with specified attributes.
     * @param name  The name of the lion.
     * @param age  The age of the lion.
     * @param species  The specific subspecies or category.
     * @param color  The color of the lion.
     * @param imagePath  The file path for the lion's image.
     */
    public Lion(String name, int age, String species, String color, String imagePath) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
        this.imagePath = imagePath;
    }

    /** Prints the lion's movement. */
    @Override
	public void move() {
    	System.out.println("Runs swiftly.\n");
    }
	
    /** Prints the lion's sound. */
    @Override
	public void makeSound() {
    	System.out.println("Roars");
    }

    /** @return The lion's name. */
    @Override
	public String getName() {
    	return name;
    }

    /** @return The lion's age. */
    @Override
	public int getAge() {
    	return age;
    }
    
    /** @return The species description. */
    @Override
    public String getSpecies() {
    	return species;
    }
    
    /** @return The color of the lion. */
    public String getColor() {
    	return color;
    }
    
    /** @return The image file path. */
    public String getImagePath() {
    	return imagePath;
    }

    /**
     * Returns a formatted string with the Lion's information.
     * @return Formatted summary of the lion.
     */
	@Override
	public String toString() {
		return String.format("Lion [Name: %s, Age: %d, Species: %s, Color: %s]",
                name, age, species, color);
	}

}

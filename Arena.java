/*
 * Class: CMSC203 32608
 * Instructor: Farnaz Eivazi
 * Description: Represents an Arena building within the circus grounds.
 * Implements the Building interface.
 * Due: 05/8/2026
 * Platform/compiler: Esclipse
 * I pledge that I have completed the programming  
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Ashley Dewitt
*/

public class Arena implements Building {
    //instance variables
    private String color;
    private double length;
    private double width;
    private String buildingType;
    private String imagePath;

    /**
     * Constructs an Arena with a specific color, dimensions, and image.
     * * @param color  The color of the arena.
     * @param length  The length of the arena.
     * @param width   The width of the arena.
     * @param imagePath   The file path for the arena's image.
     */
    public Arena(String color, double length, double width, String imagePath) {
        this.color = color;
        this.length = length;
        this.width = width;
        this.buildingType = "Arena";
        this.imagePath = imagePath;
    }

    /**
     * Updates the dimensions of the arena.
     * * @param length  The new length.
     * @param width  The new width.
     */
    @Override
	public void setSize(double length, double width) {
    	this.length = length;
    	this.width = width;
    }

    /** @return The current length of the arena. */
    @Override
	public double getLength() {
    	return length;
    }

    /** @return The current width of the arena. */
    @Override
	public double getWidth() {
    	return width;
    }
    
    /** @param color The new color to set for the arena. */
    @Override
	public void setColor(String color) {
    	this.color = color;
    }

    /** @return The current color of the arena. */
    @Override
	public String getColor() {
    	return color;
    }

    /** @param type The specific type or name for this building. */
    @Override
	public void setBuildingType(String type) {
    	this.buildingType = type;
    }

    /** @return The building type string. */
    @Override
	public String getBuildingType() {
    	return buildingType;
    }
    	
    /** @return The image file path string. */
    @Override
    public String getImagePath() {
    	return imagePath;
    }  
   
    /**
     * Returns a formatted string detailing the Arena's type, color, and size.
     * * @return A formatted string with the Arena's details.
     */
    @Override
    public String toString() {
        return String.format("\nBuilding Type: %s \nColor: %s \nSize: %.1f x %.1f\n", buildingType, color, length, width);      
    }
}

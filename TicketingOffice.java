/*
 * Class: CMSC203 32608
 * Instructor: Farnaz Eivazi
 * Description: Represents a Ticketing Office building.
 * Due: 05/8/2026
 * Platform/compiler: Esclipse
 * I pledge that I have completed the programming  
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Ashley Dewitt
*/

public class TicketingOffice implements Building {
	//instance variables
    private String color;
    private double length;
    private double width;
    private String buildingType;
    private String imagePath;

    /**
     * Constructs a Ticketing Office with dimensions and image.
     * @param color  Building color.
     * @param length  Building length.
     * @param width  Building width.
     * @param imagePath  Path to the office image.
     */
    public TicketingOffice(String color, double length, double width, String imagePath) {
        this.color = color;
        this.length = length;
        this.width = width;
        this.buildingType = "Ticketing Office";
        this.imagePath = imagePath;
    }

    /**
     * Sets the dimensions of the ticketing office.
     * @param length  The new length of the building.
     * @param width   The new width of the building.
     */
    @Override
	public void setSize(double length, double width) {
    	this.length = length;
    	this.width = width;
    }

    /** @return The length of the building. */
    @Override
	public double getLength() {
    	return length;
    }

    /** @return The width of the building. */
    @Override
	public double getWidth() {
    	return width;
    }
    
    /** @param color The color for the building's exterior. */
    @Override
	public void setColor(String color) {
    	this.color = color;
    }

    /** @return The current color of the building. */
    @Override
	public String getColor() {
    	return color;
    }

    /** @param type The type of the building. */
    @Override
	public void setBuildingType(String type) {
    	this.buildingType = type;
    }

    /** @return The string representing the building type. */
    @Override
	public String getBuildingType() {
    	return buildingType;
    }
    
    /** @return The file path string for the building image. */
    public String getImagePath() {
    	return imagePath;
    }
    
    /**
     * Returns the Ticketing Office details.
     * @return Returns the Ticketing Office details.
     */
    @Override
    public String toString() {
        return String.format("\nBuilding Type: %s \nColor: %s \nSize: %.1f x %.1f\n", buildingType, color, length, width);
    }
}

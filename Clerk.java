/*
 * Class: CMSC203 32608
 * Instructor: Farnaz Eivazi
 * Description: Represents a Clerk employee in the circus.
 * Extends the Person abstract class
 * Due: 05/8/2026
 * Platform/compiler: Esclipse
 * I pledge that I have completed the programming  
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Ashley Dewitt
*/
public class Clerk extends Person {

	/**
     * Constructs a new Clerk with the provided details.
     * @param name   Name of the clerk.
     * @param age   Age of the clerk.
     * @param yearsWorked   Total years of employment.
     * @param job   Specific job title.
     * @param imagePath   Path to the clerk's display image.
     */
    public Clerk(String name, int age, int yearsWorked, String job, String imagePath) {
        super(name, age, yearsWorked, job, imagePath);
    }
   
    /**
     * Returns a string of the Clerk and their details.
     * @return Formatted string of the clerks details
     */
    @Override
    public String toString() {
        return "Clerk - " + super.toString();
    } 
     
}

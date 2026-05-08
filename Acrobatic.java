/*
 * Class: CMSC203 32608
 * Instructor: Farnaz Eivazi
 * Description: Represents an acrobatic performer in Bob's Circus.
 * Inherits traits from the Person abstract class.
 * Due: 05/8/2026
 * Platform/compiler: Esclipse
 * I pledge that I have completed the programming  
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Ashley Dewitt
*/

public class Acrobatic extends Person {
   
	/**
     * Constructs a new Acrobatic performer with specified details.
     * * @param name  The name of the performer.
     * @param age     The age of the performer.
     * @param yearsWorked    Number of years the performer has been with the circus.
     * @param job    The specific acrobatic role
     * @param imagePath   The file path for the performer's image.
     */
    public Acrobatic(String name, int age, int yearsWorked, String job, String imagePath) {
        super(name, age, yearsWorked, job, imagePath);
    }
  
    /**
     * Returns a string representation of the acrobat.
     * * @return A formatted string with the acrobat's details.
     */
    @Override
    public String toString() {
        return "Acrobatic - " + super.toString();     
    }   
}

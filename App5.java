/***************************************************************
 * Name: Max Ramos
 * Date: April 4, 2026
 * Assignment: SDC230 Week 5 PA - Inheritance & Overriding
 *
 * Main application (program) class.
 * In this application we will demonstrate the concept of inheritance
 * and overriding by instantiating Animal and Cat objects and printing
 * their properties before and after updating them.
 */

public class App5 {
    public static void main(String[] args) throws Exception {
        // Print a header line
        System.out.println("Max Ramos - Week 5 PA - Inheritance & Overriding");
        System.out.println();

        // Instantiate Animal and Cat objects
        Animal a = new Animal("Roo", 2);
        Cat c = new Cat("Fluffy", 4, "meow");

        // Print each object's properties
        a.printAnimal();
        c.printAnimal();

        // Update the objects' properties
        a.setName("Flipper");
        a.setLegs(0);

        c.setName("Garfield");
        c.setLegs(4);
        c.setSound("I'M HUNGRY");

        // Print each object's properties again
        a.printAnimal();
        c.printAnimal();
    }
}
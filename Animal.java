/***************************************************************
 * Name: Max Ramos
 * Date: April 4, 2026
 * Assignment: SDC230 Week 5 PA - Inheritance & Overriding
 *
 * Animal class.
 * This is the superclass (or base class) that provides the generic
 * information shared by all Animal objects. In this case, the generic
 * information is the animal's name and number of legs.
 */

public class Animal {
    // Class properties
    private String Name;
    private int Legs;

    // Constructor
    public Animal(String name, int legs) {
        Name = name;
        Legs = legs;
    }

    // Functions to get and set class properties
    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public int getLegs() {
        return Legs;
    }

    public void setLegs(int legs) {
        Legs = legs;
    }

    // Function to print the Animal's information
    public void printAnimal() {
        System.out.printf("The Animal's name is %s and it has %d legs.%n", Name, Legs);
    }
}
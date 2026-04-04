/***************************************************************
 * Name: Max Ramos
 * Date: April 4, 2026
 * Assignment: SDC230 Week 5 PA - Inheritance & Overriding
 *
 * Cat class.
 * This is a subclass (or derived class) that extends Animal and
 * provides specific information for a cat. In this case, the specific
 * information is the sound the cat is making.
 */

public class Cat extends Animal {
    // Class property
    private String Sound;

    // Constructor
    public Cat(String name, int legs, String sound) {
        super(name, legs);
        Sound = sound;
    }

    // Functions to get and set class properties
    public String getSound() {
        return Sound;
    }

    public void setSound(String sound) {
        Sound = sound;
    }

    // Function to print the Cat's information, overriding the superclass function
    @Override
    public void printAnimal() {
        System.out.printf("The Cat's name is %s, it has %d legs and is making a %s sound.%n",
                getName(), getLegs(), Sound);
    }
}
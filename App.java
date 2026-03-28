/*
 * Name: Max Ramos
 * Date: March 26, 2026
 * Assignment: SDC230 Performance Assessment - Calculations & Unique Numbers
 * Description: This class collects 10 integer values from the user, stores them
 * in an array, creates an ArrayList of unique values, and displays the count,
 * sum, and average for both collections.
 */

import java.util.ArrayList;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[10];
        ArrayList<Integer> uniqueNumbers = new ArrayList<>();

        System.out.println("Max Ramos - Week 3 PA Calculations & Unique Numbers");
        System.out.println();

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Please enter an integer value: ");
            numbers[i] = input.nextInt();

            if (!uniqueNumbers.contains(numbers[i])) {
                uniqueNumbers.add(numbers[i]);
            }
        }

        System.out.println();

        int arrayCount = numbers.length;
        int arraySum = calculateSum(numbers);
        int arrayAverage = arraySum / arrayCount;

        System.out.println("The count of integers entered is: " + arrayCount);
        System.out.println("The sum of integers entered is: " + arraySum);
        System.out.println("The average of integers entered is: " + arrayAverage);

        System.out.println();

        int uniqueCount = uniqueNumbers.size();
        int uniqueSum = calculateSum(uniqueNumbers);
        int uniqueAverage = uniqueSum / uniqueCount;

        System.out.println("The count of unique integers entered is: " + uniqueCount);
        System.out.println("The sum of unique integers entered is: " + uniqueSum);
        System.out.println("The average of unique integers entered is: " + uniqueAverage);

        input.close();
    }

    public static int calculateSum(int[] values) {
        int sum = 0;
        for (int value : values) {
            sum += value;
        }
        return sum;
    }

    public static int calculateSum(ArrayList<Integer> values) {
        int sum = 0;
        for (int value : values) {
            sum += value;
        }
        return sum;
    }
}
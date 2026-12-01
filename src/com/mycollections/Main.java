/**
 *  Java program to store, modify, and update numbers in a ArrayList collection.
 */

package com.mycollections;

import java.util.ArrayList;
import java.util.List;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Create.
        List<Integer> numbers = new ArrayList<>();

        // Add.
        numbers.add(2);
        numbers.add(3);
        numbers.add(1);
        numbers.add(2);
        numbers.add(5);
        numbers.add(9);
        numbers.add(4);
        numbers.add(7);
        numbers.add(8);

        // Printing all numbers.
        System.out.println(numbers); // Output: [2, 3, 1, 2, 5, 9, 4, 7, 8]

        // Printing quantity of unique numbers.
        System.out.println("Size of numbers collection: " + numbers.size()); // Output: Size of numbers collection: 9

        // Update.
        numbers.add(6);
        numbers.add(11);

        // Printing modified collection.
        System.out.println(numbers); // Output: [2, 3, 1, 2, 5, 9, 4, 7, 8, 6, 11]

        // Printing quantity of unique numbers.
        System.out.println("Size of numbers collection: " + numbers.size()); // Output: Size of numbers collection: 11

        // Clear.
        numbers.clear();

    }
}
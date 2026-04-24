/**
 *  Java program to demonstrate Optional class.
 */
package com.example;

import java.util.Optional;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Creating an array of Strings.
        String[] arr = new String[5];

        // Getting an element with index 2.
        System.out.println(arr[2]); // Output: null

        // Calling method on null will produce java.lang.NullPointerException.
        // System.out.println(arr[2].toLowerCase()); // Output: java.lang.NullPointerException

        // To avoid java.lang.NullPointerException let's try Optinal class.
        Optional<String> arrCopyOf2Element = Optional.ofNullable(arr[2]);

        // Printing the result of calling method on null with Optional class.
        System.out.println(arrCopyOf2Element.toString().toLowerCase()); // Output: optional.empty

    }
}
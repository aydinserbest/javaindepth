package com.semanticsquare.methods;

public class Demo2 {
    static double sum(double a, double b) {
        return a + b;
    }
    static double  avg(double a, double b ) {
        double sum = sum(a, b); // Rule: a method can call another method, this is software re-use and promotes modularity
        //we can also call sum() directly in the return statement: return sum(a, b) / 2;
        //we are preventing code duplication by reusing the sum() method instead of writing a + b again in the avg() method.
        //and also if we need to change the logic of how we calculate the sum in the future, we only need to update the sum() method, and the avg() method will automatically use the updated logic without any changes needed.
        //and it helps code readability, as it clearly indicates that the average is calculated based on the sum of the two numbers, making it easier for other developers to understand the code at a glance.
        return sum / 2;
    }

    // Purpose: a minimal placeholder method used to demonstrate
    // how to pass an int array and a target value as method arguments from main.
    // Note: this stub always returns true; real search logic is shown in searchNumber().
    static boolean search(int[] list, int target) {
        return true;
    }

    // Purpose: searches for one target character inside a String.
    // Parameter str: the text we want to scan character by character.
    // Parameter target: the character we are trying to find inside that text.
    static boolean searchAlphabet(String str, char target) {
        // Loop through the String from index 0 to the last character.
        for (int i = 0; i < str.length(); i++) {
            // Compare the current character with the target character.
            if (str.charAt(i) == target) {
                // Return immediately when a match is found.
                return true;
            }
        }
        // If the loop finishes, the target character does not exist in the String.
        return false;
    }

    // Purpose: searches for one target number inside an int array.
    // Parameter arr: the array that will be checked element by element.
    // Parameter target: the number we want to find in that array.
    static boolean searchNumber(int[] arr, int target) {
        // Enhanced for-loop: reads each number in the array one by one.
        for (int num : arr) {
            // Compare the current array value with the target number.
            if (num == target) {
                // Return immediately when the target number is found.
                return true;
            }
        }
        // If no array element matches the target, return false.
        return false;
    }

    public static void main(String[] args) {
        double average = avg(10.5, 20.3);
        System.out.println("The average is: " + average);

        // Demo call: pass an int array and a target value to a method.
        int[] list = {1, 2, 3, 4, 5};
        int target = 3;
        boolean found = search(list, target); // Uses the placeholder search() method above.
        System.out.println("Is " + target + " found in the list? " + found);

        //Demo call: passing array with new keyword
        boolean foundWithNew = search(new int[]{1, 2, 3, 4, 5}, target);
        System.out.println("Is " + target + " found in the new list? " + foundWithNew);

        String str = "Hello, World!";
        char targetChar = 'o';

        // Example 1: searchAlphabet checks whether 'o' exists in the String.
        boolean foundChar = searchAlphabet(str, targetChar);
        System.out.println("Is '" + targetChar + "' found in \"" + str + "\"? " + foundChar);

        // Example 2: this call tests a character that does not exist in the String.
        boolean notFoundChar = searchAlphabet(str, 'z');
        System.out.println("Is 'z' found in \"" + str + "\"? " + notFoundChar);

        // Example 3: searchNumber checks whether 3 exists in the array.
        boolean foundNumber = searchNumber(new int[]{1, 2, 3, 4, 5}, 3);
        System.out.println("Is 3 found in the array? " + foundNumber);

        // Example 4: this call tests a number that does not exist in the array.
        boolean notFoundNumber = searchNumber(new int[]{1, 2, 3, 4, 5}, 6);
        System.out.println("Is 6 found in the array? " + notFoundNumber);
    }
}

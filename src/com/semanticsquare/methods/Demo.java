package com.semanticsquare.methods;

public class Demo {
    static double sum(double a, double b) { // Rule: the return type is written immediately before the method name
        return a + b;
    }
    static int  add(int a, boolean b ) {
        return a + (b ? 1 : 0); // Rule: method parameters may have different types
    }


    public static void main(String[] args) {
        double result = sum(10.5, 20.3);
        System.out.println("The sum is: " + result);

        // Rule: widening = automatic conversion from a smaller compatible type to a larger one
        // Rule: narrowing = conversion from a larger type to a smaller one; data loss may occur
        // Rule: cast = an explicit conversion written by the programmer, for example: (int)

        // Rule: a method call is valid when argument order and types match the parameter list.
        double sumWithInts = sum(10, 20); // Valid: widening conversion from int to double
        System.out.println("sum(10, 20): " + sumWithInts);

        double sumWithFloatAndInt = sum(10.5f, 20); // Valid: widening conversion from float and int to double
        System.out.println("sum(10.5f, 20): " + sumWithFloatAndInt);

        int firstNumber = 7;
        int secondNumber = 3;
        double sumWithVariables = sum(firstNumber, secondNumber); // Valid: widening conversion from int variables to double parameters
        System.out.println("sum(firstNumber, secondNumber): " + sumWithVariables);

        byte byteArg = 8;
        short shortArg = 12;
        double sumWithSmallTypes = sum(byteArg, shortArg); // Valid: widening conversion from byte and short to double
        System.out.println("sum(byteArg, shortArg): " + sumWithSmallTypes);

        long longArgForSum = 50L;
        double sumWithLong = sum(longArgForSum, 0.75); // Valid: widening conversion from long to double
        System.out.println("sum(longArgForSum, 0.75): " + sumWithLong);

        // Rule: a narrowing conversion requires an explicit cast.
        int narrowedSum = (int) sum(2.9, 3.4); // Valid: narrowing conversion from double to int with an explicit cast
        System.out.println("(int)sum(2.9, 3.4): " + narrowedSum);

        // Rule: for add(int, boolean), the first argument must be numeric and the second must be boolean.
        int addResult = add(5, true);
        System.out.println("The add result is: " + addResult);

        addResult = add(5, false);
        System.out.println("The add result is: " + addResult);

        int addWithByte = add((byte) 4, true); // Valid: widening conversion from byte to int
        System.out.println("add((byte)4, true): " + addWithByte);

        int addWithChar = add('A', false); // Valid: widening conversion from char to int; 'A' has the numeric value 65
        System.out.println("add('A', false): " + addWithChar);

        short shortArgForAdd = 9;
        int addWithShort = add(shortArgForAdd, true); // Valid: widening conversion from short to int
        System.out.println("add(shortArgForAdd, true): " + addWithShort);

        long longArgForAdd = 15L;
        int addWithLongCast = add((int) longArgForAdd, true); // Valid: narrowing conversion from long to int with an explicit cast
        System.out.println("add((int)longArgForAdd, true): " + addWithLongCast);

        double doubleArgForAdd = 6.8;
        int addWithDoubleCast = add((int) doubleArgForAdd, false); // Valid: narrowing conversion from double to int with an explicit cast
        System.out.println("add((int)doubleArgForAdd, false): " + addWithDoubleCast);

        // Rule: the following examples are intentionally invalid and remain commented out so the file still compiles.
        // add(false, 5);      // Invalid: wrong argument order; the method expects (int, boolean)
        // add(5L, true);      // Invalid: narrowing conversion from long to int requires a cast
        // add(5, 1);          // Invalid: type mismatch; the second argument must be boolean
        // add(3.2, true);     // Invalid: narrowing conversion from double to int requires a cast
        // sum(true, 2.0);     // Invalid: type mismatch; boolean is not a numeric type
        // int x = sum(1, 2);  // Invalid: narrowing conversion from double to int requires a cast
    }

}
/*
This class demonstrates basic method calls in Java.
It focuses on parameter order, argument type compatibility,
widening conversions, narrowing conversions, and explicit casts.
*/

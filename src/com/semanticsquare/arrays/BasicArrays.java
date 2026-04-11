package com.semanticsquare.arrays;

import java.util.Arrays;

public class BasicArrays {
    /*
    there are 3 ways to create an array:
    1. dataType[] arrayName = new dataType[size];
    2. dataType[] arrayName = {value1, value2, value3
    3. dataType[] arrayName = new dataType[]{value1, value2, value3}
     */
    /*
    array is an object, if you do not initialize it, the object reference will be null,
    and if you try to access the elements of the array, you will get a NullPointerException,
    because you are trying to access the elements of a null object reference, which is not allowed in Java.

     */
    static int[] scoresOfStudents; // this is an array reference variable, it can hold the reference to an array object,
    // but it is not initialized yet, so it is null by default.

    public static void main(String[] args) {
        //firstWayOfArrayInitialization();
        //secondWayOfArrayInitialization();
        //thirdWayOfArrayInitialization();

        // System.out.println(scoresOfStudents[0]); // this will throw a NullPointerException, because scoresOfStudents is null,
        // and we are trying to access the first element of the array, which is not allowed in Java, because it is null.

        //printArray();
        //secondWayOfArrayInitialization();
    }

    private static void firstWayOfArrayInitialization() {
        System.out.println("\nArrays:"); // \n, new line demektir; yani bir alt satıra geç anlamına gelir.
        // Arrays: yazısından önce bir satır boşluk bırakır

        //int array which represents the scores of 5 students in a class
        int[] scores = new int[5]; // this creates an array of integers with a size of 5.
        // The array is initialized with default values (0 for int).
        //size of array is fixed at the time of creation, and it cannot be changed later.
        //and it will also have same data type, which is int in this case.
        //it is also an object, we can see new keyword, which is used to create an instance of the array.
        //by default, if you create an array, the elements will get initialized with default values of the type of the array,
        // in this example int and , the elements of int array will be initialized with 0, because 0 is the default value for int type in Java,
        // false for boolean, null for objects, etc.
        System.out.println("Midterm-1: " + scores[0]); // this will print the first element of the array,
        System.out.println("Midterm-2: " + scores[1]); // this will print the second element of the array,
        System.out.println("Midterm-3: " + scores[2]); // this will print the third element of the array,
        System.out.println("Final : " + scores[3]); // this will print the fourth element of the array,
        System.out.println("Project : " + scores[4]); // this will print the fifth element of the array,
        //in this case, all the elements of the array will be 0, because type of array is int,
        // because we have not assigned any values to the array yet.
        //they need to be initialized before we can use them, otherwise they will have default values.

        //let's initialize it:
        scores[0] = 85; // this will assign the value 85 to the first element of the array,
        scores[1] = 90; // this will assign the value 90 to the
        scores[2] = 78; // this will assign the value 78 to the third element of the array,
        scores[3] = 92; // this will assign the value 92 to the fourth element of the array,
        scores[4] = 88; // this will assign the value 88 to the fifth element of the array,
        //now we have assigned values to the array, we can print them again:
        System.out.println("\nArrays after the elements initialized:");
        System.out.println("Midterm-1: " + scores[0]); // this will print the first element of the array, which is 85,
        System.out.println("Midterm-2: " + scores[1]); // this will print the second element of the array, which is 90,
        System.out.println("Midterm-3: " + scores[2]); // this will
        System.out.println("Final : " + scores[3]); // this will print the fourth element of the array, which is 92,
        System.out.println("Project : " + scores[4]); // this will print the fifth element of the array, which is 88,

        scores[0] = 95; // this will assign the value 95 to the first element of the array, which is Midterm-1,
        System.out.println("\nAfter updating Midterm-1 score:");
        System.out.println("Midterm-1: " + scores[0]); // this will print the first element of the array, which is now updated to 95,
        //  scores[1] = 100L; // this line will cause a compile-time error, because we are trying to assign a long value (100L) to an int array (scores), which is not allowed in Java,
        // because long is a larger data type than int, and it cannot be implicitly converted to int without explicit casting, and it will cause a compile-time error.
        scores[2] = (int) 100L; // this will assign the value 100 to the second element of the array, which is Midterm-2, after casting the long value to int,

        byte b = 10;
        scores[3] = b; // this will assign the value 10 to the fourth element of the array, which is Final, because byte can be implicitly converted to int without any issues,
        System.out.println(scores[3]);

    }

    private static void secondWayOfArrayInitialization() {
        //array initialization using array literal

        int[] scores = new int[]{85, 90, 78, 92, 88}; // this way of initializing, you should not specify the size of the array, because it is determined by the number of elements in the array literal, which is 5 in this case,
        //if you do , you will get an compile-time error, because you cannot specify the size of the array when you are using the array literal to initialize the array, because it is determined by the number of elements in the array literal, which is 5 in this case,
        //the size will be inferred from the number of elements in the array literal, implicitly
        System.out.println("Midterm-1: " + scores[0]);
        System.out.println("# exams: " + scores.length); // this will print the length of the array, which is 5, because there are 5 elements in the array literal,
        //length is a property of the array object, it returns the number of elements in the array, and it is not a method,
        // so we do not use parentheses when we access it, we just use scores.length, not scores.length(),
    }

    private static void thirdWayOfArrayInitialization() {
        int[] scores = {85, 90, 78, 92, 88}; // this creates an array of integers with the values 85, 90, 78, 92, and 88,
        // the size of the array is determined by the number of elements in the array literal, which is 5 in this case,
        // and it will also have same data type, which is int in this case.
        System.out.println("Midterm-1: " + scores[0]); // this will print the first element of the array, which is 85,
        System.out.println("Midterm-2: " + scores[1]); // this will print the second element of the array, which is 90,
        System.out.println("Midterm-3: " + scores[2]); // this will print the third element of the array, which is 78,
        System.out.println("Final : " + scores[3]); // this will print the fourth element of the array, which is 92,
        System.out.println("Project : " + scores[4]); // this will print the fifth element of the array, which is 88,
    }

    static void printArray() {
        int[] scores = {85, 90, 78, 92, 88};
        System.out.println(scores); // prints memory address e.g. [I@7b23ec81, not the elements.
        // toString() is a built-in method inherited from Object class — the root of all Java classes.
        // since int[] does not override toString(), Object's default implementation is used,
        // which returns [type_code]@[hashcode] instead of the array's contents.
        System.out.println(Arrays.toString(scores)); // prints [85, 90, 78, 92, 88] — correct way to print array elements.
        // Arrays.toString() is a static utility method from java.util.Arrays class (part of Java standard library).
        // it iterates over each element, converts them to String, and returns a single formatted String like "[85, 90, 78, 92, 88]".
        // unlike plain println(scores), it does not call toString() on the array object itself,
        // so it bypasses the [type_code]@[hashcode] output and prints the actual contents instead.
    }

    static void studentArrayFirstOption() {
        Student[] students = new Student[3]; // this creates an array of Student objects with a size of 3, but the elements are not initialized yet, so they are null by default.
        students[0] = new Student(); // this will create a new Student object and assign it to the first element of the array,
        students[1] = new Student(); // this will create a new Student object and assign it to the second element of the array,
        students[2] = new Student(); // this will create a new Student object and assign it to the third element of the array,
        // now we have initialized the elements of the array, we can access the properties and methods of the Student objects
        students[0].name = "Alice"; // this will assign the value "Alice" to the name property of the first Student object in the array,
        students[1].name = "Bob"; // this will assign the value "Bob" to the name property of the second Student object in the array,
        students[2].name = "Charlie"; // this will assign the value "Charlie" to the name property of the third Student object in the array,
        System.out.println(students[0].name); // this will print the name of the first Student object in the array, which is "Alice",
        System.out.println(students[1].name); // this will print the name of the second Student object in the array, which is "Bob",
        System.out.println(students[2].name); // this will print the name of the third Student object in the array, which is "Charlie",
        System.out.println(students[0].age); // this will print the age of the first Student object in the array, which is 0, because we have not assigned any value to the age property yet, and it is initialized with the default value of int type, which is 0,

    }

    static void studentsArraySecondInitialize() {
        Student[] students = {new Student(), new Student(), new Student()}; // this creates an array of Student objects with a size of 3, and initializes the elements with new Student objects,
        // now we have initialized the elements of the array, we can access the properties and methods of the Student objects
        students[0].name = "Alice"; // this will assign the value "Alice" to the name property of the first Student object in the array,
        students[1].name = "Bob"; // this will assign the value "Bob" to the name property of the second Student object in the array,
        students[2].name = "Charlie"; // this will assign the value "Charlie" to the name property of the third Student object in the array,
        System.out.println(students[0].name); // this will print the name of the first Student object in the array, which is "Alice",
        System.out.println(students[1].name); // this will print the name of the second Student object in the array, which is "Bob",
        System.out.println(students[2].name); // this will print the name of the third Student object in the array, which is "Charlie",
    }

    static void studentArrayThirdOption() {
        Student[] students = new Student[]{new Student(), new Student(), new Student()}; // this creates an array of Student objects with a size of 3, and initializes the elements with new Student objects,
        // now we have initialized the elements of the array, we can access the properties and methods of the Student objects
        students[0].name = "Alice"; // this will assign the value "Alice" to the name property of the first Student object in the array,
        students[1].name = "Bob"; // this will assign the value "Bob" to the name property of the second Student object in the array,
        students[2].name = "Charlie"; // this will assign the value "Charlie" to the name property of the third Student object in the array,
        System.out.println(students[0].name); // this will print the name of the first Student object in the array, which is "Alice",
        System.out.println(students[1].name); // this will print the name of the second Student object in the array, which is "Bob",
        System.out.println(students[2].name); // this will print the name of the third Student object in the array, which is "Charlie",
    }
    static void differentArrayOptions() {
        char[] chars = {'A', 'B', 'C'}; // this creates an array of char with a size of 3, and initializes the elements with 'A', 'B', and 'C',
        String[] strings = {"Hello", "World"}; // this creates an array of String
        // with a size of 2, and initializes the elements with "Hello" and "World",
        double[] doubles = {3.14, 2.718, 1.618}; // this creates an array of double with a size of 3, and initializes the elements with
        // 3.14, 2.718, and 1.618,
        boolean[] booleans = {true, false, true}; // this creates an array of boolean with a size of 3, and initializes the elements with true, false, and true

    }
}
/*
println her zaman sonuna otomatik olarak yeni satır ekler. Yani çıktı şöyle olur:
[I@7b23ec81
[85, 90, 78, 92, 88]
İkisi zaten ayrı satırlara iner. \n sadece araya ekstra boş satır eklemek istediğinde kullanılır.
Karşılaştırma:

// \n olmadan — iki satır, aralarında boşluk yok
System.out.println(scores);               // [I@7b23ec81
System.out.println(Arrays.toString(scores)); // [85, 90, 78, 92, 88]

// \n ile — iki satır, aralarında boş bir satır var
System.out.println(scores);                   // [I@7b23ec81
System.out.println("\n" + Arrays.toString(scores)); //
                                                    // [85, 90, 78, 92, 88]
kodunda \n gerekmez, her println zaten bir alta iner.
 */

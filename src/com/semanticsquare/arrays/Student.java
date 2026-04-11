package com.semanticsquare.arrays;

public class Student {
    static int computeCount;

    int id;
    String name;
    String gender;
    int age;
    long phone;
    double gpa;
    char degree;

    boolean international;
    double tuitionFees = 12000.0;
    double internationalFees = 5000.0;

    int [] scores;


    void compute() {
        computeCount = computeCount + 1;

        int nextId = id + 1;

        if(international) {
            tuitionFees = tuitionFees + internationalFees;
        }
        System.out.println("\nid: " + id);
        System.out.println("nextId: " + nextId);
        System.out.println("name: " + name);
        System.out.println("gender: " + gender);
        System.out.println("age: " + age);
        System.out.println("gpa: " + gpa);
        System.out.println("tuitionFees: " + tuitionFees);
        System.out.println("computeCount: " + computeCount);
    }
    static com.semanticsquare.arrays.Student student4; // Class-level (static) reference field; since it is not initialized, its default value is null.
// Accessing an instance member through this null reference (e.g., student4.id = 1003) compiles, but throws NullPointerException at runtime.


    public static void main(String[] args) {
        com.semanticsquare.arrays.Student student1 = new com.semanticsquare.arrays.Student(); //Student object is created here
        student1.id = 1000;
        student1.name = "John";
        student1.gender = "male";
        student1.age = 18;

        student1.phone = 223_456_7890L;
        student1.gpa = 3.8;
        student1.degree = 'B';

        student1.international = false;
        student1.compute();

        //let's create a second student object:
        com.semanticsquare.arrays.Student student2 = new com.semanticsquare.arrays.Student(); //Student object is created here
        student2.id = 1001;
        student2.name = "Mike";
        student2.gender = "male";
        student2.age = 21;

        student2.phone = 223_456_8899L;
        student2.gpa = 3.4;
        student2.degree = 'M';

        student2.international = true;
        student2.compute();

        com.semanticsquare.arrays.Student student3 = new com.semanticsquare.arrays.Student(); //Student object is created here
        student3.id = 1002;
        student3.name = "Sara";
        student3.gender = "female";
        student3.age = 19;
        student3.phone = 223_456_9999L;
        student3.gpa = 3.9;
        student3.degree = 'B';
        student3.international = true;
        student3.compute();

        //student4.id = 1003; this line will throw NullPointerException at runtime
        // because student4  reference  has not been initialized and thus has a default value of null.
        // When we try to access a null reference properties, it results in a NullPointerException since there is no actual object to reference.
        // To avoid the NullPointerException, we need to initialize student4 before accessing its instance members.

        System.out.println("\nstudent computeCount: " + com.semanticsquare.arrays.Student.computeCount);

    }
}

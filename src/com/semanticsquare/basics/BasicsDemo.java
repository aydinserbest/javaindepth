package com.semanticsquare.basics;

public class BasicsDemo {

    /*
        System.out.println();
        System is a class in Java library,
        .out is a variable of that class,
        we reach "out" variable with System.out
        and out variable corresponds an object and this object has a method
        named println
    */
	static void print() {                // Static method, can be called without creating an object,
                                          //without main method, the program can not be executed,
                                        //this method needs to be called in a main method
    System.out.println("\n\nInside print ..."); 
                                       // Prints two blank lines, then text, then moves to a new line

    System.out.println("Hello, world!!"); 
                                       // Prints text and moves cursor to the next line

    System.out.println();              // Prints an empty line (just a line break)

    System.out.print("Hello, world!!"); 
                                       // Prints text but stays on the same line

    System.out.println("Hello,");      
                                       // Continues on same line, then moves to next line

    System.out.print(" ");             // Prints a single space, cursor stays on same line

    System.out.print("world!!");       // Prints text, cursor remains on the same line
  }

  public static void main(String[] args) { // Program entry point (execution starts from main method)
                                            // we need main method, JVM would look for main method
                                            // zonder main method, it fails-can not be executed
                                       
    print();                            // Calls the print() method

    /*
        with System.out.print() method, cursor stays with the next of (), at the same line
        it doesn't make forward to the next-below line,
        with System.out.println() method, cursor goes to the next line
    */
    int i = 5;
    int j = 3;
    System.out.print(i + j);
    System.out.println();
    System.out.println(i - j);
    System.out.println(i / j);
    /*
        System.out.print(); parametresiz çalışmaz, compiler hata verir
        System.out.println(); parametresiz çalışır
    */
  }        
}
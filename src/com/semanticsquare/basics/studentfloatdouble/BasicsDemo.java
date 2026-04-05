package com.semanticsquare.basics.studentfloatdouble;

import java.math.BigDecimal;
public class BasicsDemo {
    //if you need exact results
        //you should avoid double and float

    //item 48: avoid float and double if exact answers are required

  public static void main(String[] args) {                              
    System.out.println(1 - 0.9);  //it prints 0.09999999999999998 , not 0.1 
    System.out.println(0.1 + 0.2);         //it prints 0.30000000000000004, not 0.3, slightly a larger number
    //reason: numbers like .1,.2... can not be accurately represented within computers
    //it is because the format that computers use : IEEE 754 format
    //binary floating format
    //it's an issue of all languages, not only java
    //because of truncated - aproximation

    double price = 1000;
    double discountPercent = 0.9;
    double discountAmount = price * discountPercent;

    System.out.println(price - discountAmount);  //it prints 100.0
    System.out.println(price * (1 - discountPercent)); //it prints 99.99999999999997

    //what is recommended is using the class in Java -BigDecimal especially for money
    //where you need exact results
    BigDecimal first = new BigDecimal("0.1");
    BigDecimal second = new BigDecimal("0.2");
    System.out.println(first.add(second)); //it prints exact result 0.3

    //but bigDecimal is slow
  }        
}
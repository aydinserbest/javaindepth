package com.semanticsquare.basics.studentinttypes;

class School {
	//there are two types of Integer literals:
			//int literals and long literals
	//int literals are:
	char letter = 65;  //int literal, 'A' karakteri olur
	int id = 1000;
	byte age = 18;
	short rank = 165;

	//long literals:
	long phone = 1234567890L;

	// int literals can be assigned to 5 data types: byte, short, int, long, char
	// (if the value is within the target type's range)
	// but long literal can only be assigned to long type
	/*
		Int literal atanabilir:

	byte (değer -128 to 127 arasındaysa)
	short (değer -32,768 to 32,767 arasındaysa)
	int (her zaman)
	long (widening - her zaman)
	char (değer 0 to 65,535 arasındaysa) 
	*/

	void compute() {
		System.out.println("id is: " + id);
		System.out.println("age is: " + age);
		System.out.println("rank is: " + rank);
		System.out.println("phone is: " + phone);
	}

	public static void main(String[] args) {
	    School s = new School();
	    s.compute();
	    
	}
}
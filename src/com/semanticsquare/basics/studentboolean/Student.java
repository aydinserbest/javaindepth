package com.semanticsquare.basics.studentboolean;

class Student {
	//boolean international = true; double// default value is false
	//let's remove true:
	boolean international; //it prints 12000 now
	double tutionFees = 12000.0;
	double internationalFees = 5000.0;

	
	void compute() {
		if(international) {
			tutionFees = tutionFees + internationalFees;
		}
		System.out.println("tutionFees is: " + tutionFees);
		

	}
	public static void main(String[] args) {
	    Student s = new Student();
	    s.compute(); 

	}
}
/*
	== is called equality operator
	above, in the example , we do not need to write international==true
	because in the second line we declared it as true:boolean international = true;

	so if(international) { is always true
*/
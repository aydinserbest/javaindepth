package com.semanticsquare.basics.studentvariableKinds;

class Student_Hard_Coded {
	//here we're hard coding the state
	//we shouldn't be doing that
	//if we want to create a second Student object who will have different state
	//how would that be possible?
	//Student state is defined here hard-coded
	//if we cwant to create another Student object and give that a different state:
	//with different name, age...etc.
	//so that we need to initialize it another way !!!
	//first way: using dot operator with instance of Student 
	// student1.id =...
	
	int id = 1000;
	String name = "John";
	String gender = "male";
	int age = 18;

	long phone = 223_456_7890L;
	double gpa = 3.8;
	char degree = 'B';
	
	boolean international; 
	double tutionFees = 12000.0;
	double internationalFees = 5000.0;
	

	void compute() {
		int nextId = id + 1;
		
		if(international) {
			tutionFees = tutionFees + internationalFees;
		}
		System.out.println("tutionFees is: " + tutionFees);
		
	}
	public static void main(String[] args) {
	    Student_Hard_Coded s = new Student_Hard_Coded(); //Student object is created here
	    s.compute(); 
	}
}
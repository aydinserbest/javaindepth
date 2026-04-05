package com.semanticsquare.basics.studentinttypes;

class Student {
	//there are two types of Integer literals:
			//int literals and long literals
	int id = 1000;
	byte age = 18;
	//byte rank = 165; //error: incompatible types: possible lossy conversion from int to byte
					//it says actually: the value 165 is outside of the range byte type
					//we know that byte range is -128 to 127 so we're getting compilation error
				//this a literal type of int
			//in java we have only int literal and long literal
				//we do not have byte literal or literals of type short
			//to work it, we need to use assign the value 165 to int,long or short, 
			//a larger data type than byte

			//so in the error message it says -from int to byte-

	short rank = 165; //we change data type from byte to short
					//short has a larger value,

	//byte rank2 = -129;
	/*
	-129 is also outside of the range,
	it will give error
	error: incompatible types: possible lossy conversion from int to byte byte rank2 = -129;
	*/
	int number = 1234567890;
	//if we change number 2234567890 it gives compilation error,
			//because it falls outside of the range of int
	//int numberTooBig = 2234567890; //// ❌ error: integer number too large
					//error message will change also, it doesn't say from int to...
					//it says integer number too large
					/*
	it is complaining about literal itself
	it is a large number so we need to change it to long
	
	if we add L to the end of the value, this time literal is available but
	type issue occurse again, like from int to byte:
	int numberTooBig = 2234567890L;error: incompatible types: possible lossy conversion from long to int

	the problem is not it is inside of range value
	int num =1000L; deseydik, yine incompatible type error verirdi

	and long literal can not be assigned to int
	it is issue of value 

	upper case of lower case are available

	int,bytes,short can onlly be assigned to int type of variables

					*/
	//long bigNumber = 2234567890;
	long bigNumber = 2234567890L;
	byte rank3 = -128; //is good

	//in Java you can use underscores for value to be readable, it does not make problem
	//but it can not appear in the beginning of at the end
	//when you print, it does not show underscores with output

	long phone = 123_456_789L;

	int minValue = Integer.MIN_VALUE;
	int maxValue = Integer.MAX_VALUE;
	
	void compute() {
		System.out.println("id is: " + id);
		System.out.println("age is: " + age);
		System.out.println("rank is: " + rank);
		//System.out.println("rank2 is: " + rank2);
		System.out.println("rank3 is: " + rank3);
		System.out.println("number is: " + number);
		System.out.println("phone number is: " + phone);

		System.out.println("minimum int value is: " + minValue);
		System.out.println("maximum int value is: " + maxValue);


	}
	public static void main(String[] args) {
	    Student s = new Student();
	    s.compute(); 
	}
}
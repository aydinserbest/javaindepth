package com.semanticsquare.basics.studentfloatdouble;

class Student {
	//if you need exact results
		//you should avoid double and float

	float gpa = 3.8f;  /*
			f is mandatory -it can be lower case or upper case
				if we remove -f-, compilation error:
				error: incompatible types: possible lossy conversion from double to float

				without f, it is understood as double data type
				by default, without f, it is a double literal
				and it means we're trying to assign a double value to a float data type
				so the error occurs

				if you assign to a double type,
				in the value part, d is not mandatory but optional

				*/
	double d = 3.8e4; //e -> 3.8 times  10th power of 4 and prints 38000.0
			// e ->scientific notation

	double tooBigNumber = 3.8888888888888888888888999999999999999;  //it prints 3.888888888888889
			//it will be trancated to 15 digits,
			//because double has a precision of 15
			//that's a truncation and approximation
		//that's called a rounding
	float num = 3.8888888888888888888888888999999999999999f; //it prints  3.8888888 max 7 digits

	char degree = 'B';
	//char alphabet = C; //without single quote-' ', compiler gives error: 
			//error: cannot find symbol
	//char alphabet = "B"; // it can not be among double quotes:
		//error: incompatible types: String cannot be converted to char

	//char emptyCharacter = ''; //it can not be empty character:
			//error: empty character literal
	//but it can be space:
	char spaceCharacter = ' ';
	//those are above char literal

	//now unique code escape sequence:
	//char character uppercase B, can also be represented  in this way '\0042'
	char unicodeB = '\u0042'; //option + ?
	//u must be lowercase

	char defaultV; //default value is null and we can not print it

	String emoji = "😂";
	/*

	Java'da char yalnızca tek bir UTF-16 kod birimi (16-bit) tutar. 
	Emoji'ler genellikle 2 kod birimi gerektirdiği için String kullanmalısınız.
	*/
	String apple = "\uD83E\uDEEA";


	//1-typical initialization for char variable:
	char initializeMe = 'C';
	//2-initialize with unicode escape sequence - NOT COMMON:
	char unicodeInitialize = '\u0042'; //option + ?
	//3- initialize char variable using int literal:
	//unsigned integer scheme , 0 and positive numbers [0 to 65535], 
	//so we can assign any value in that range to a char variable
	//VERY UNCOMMON:
	char charInt = 65; //it prints A  , 65 corresponds to character A in utf16
	char charHex = 0x0041; //it prints A
	char charBinary =  0b0100_0001; //it prints A


	//if you assign a char value to an int
	//it prints the corresponding int value
	int charValue = 'A'; //it prints 65

	//if you assign an int literal to a char variable
	//it prints the corresponding UTF 16 value 
	char intValue = 65; //it prints 65


	void compute() {
		System.out.println("gpa is: " + gpa);
		System.out.println("id is: " + d);
		System.out.println("tooBigNumber is: " + tooBigNumber);
		System.out.println("num is: " + num);
		System.out.println("degree is: " + degree);
		System.out.println("unicodeB is: " + unicodeB);
		System.out.println("defaultV is: " + defaultV); //it does not print anything
		System.out.println("emoji is: " + emoji);
		System.out.println("apple is: " + apple);

		System.out.println("charInt is: " + charInt);
		System.out.println("charHex is: " + charHex);
		System.out.println("charBinary is: " + charBinary);

		System.out.println("charInt is: " + charValue); //it prints 65
		System.out.println("intValue is: " + intValue); //it prints A

	}
	public static void main(String[] args) {
	    Student s = new Student();
	    s.compute(); 

	}

}
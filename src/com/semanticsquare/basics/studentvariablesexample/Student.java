package com.semanticsquare.basics.studentvariablesexample;

class Student { // convention: there is a space after the class name , before  {
    
	//when we declared variable here, it is called as instance variable : int i;
	//but when we declared it in the methods, it is called as local variable
	//here at class level, we can also declare static variable : 
	static int time; 
	//both static and instance variables have default values
	//but local variables do not have default values

    int id = 1000;      // when we're writing our statements, they would have certain indentation,(4 spaces)
	  //before our statements, we count four spaces, it is called intendation
	//4 spaces or one tab
	// = 1000 literal initialization
	//scope of id, it starts here ,and availiable entire class, to the end of the class,
	//it means they can be used everywhere in the class

	//let's create a variable and this time initialize it with expression
	int nextId = id + 1; //we can not write this statements before id declaration, compilers gives error

	int firstNumber; //initialization is optional

				//but if we do not initialize it, it has a default value 0, if the variable type is int
				//other types have different default values
				//but if variables declared in methods, they called as local variables
				//and we have to initialize them inside method, we can not use like here
				//in methods, they do not have default values
				//compiler gets error if we try to use them without initializing in the method

	int laterAddValue;  //class level variables, we can reinitialize them inside methods or constructors
					//but we can not re-initialize it here
					//because assignment statements can not appear at class-level
	//this line will give error
	//laterAddValue = 9;

	void compute() {
		//we can re-initialize here
		laterAddValue = 8;
		System.out.println(laterAddValue);
		//local variables declaration in the method:
		int localNumber;
		//the variable above will cause an error if we use it
		//System.out.println(localNumber);  // variable localNumber might not have been initialized

		//declaration statements can appear everywhere in the class
		//above we declared id and nextİd
		//here we can declare another variable:
		int lastId = nextId + 1;
		//but in main method, when Student object created, at this instance
		//only id and nextId values will be initialized 
		//and lastId variable will be initialized only this method is invoked
		System.out.println(id);  // we left 4 spaces too from the first v of void
		System.out.println(nextId);
		System.out.println(lastId);
		System.out.println(firstNumber); //it prints 0,
									//because we did not initialize it, it has a default value 0

		//we can initialize it at he same line with declaration:
		int a = 5;
		//or we can initialize it next line:
		int b;
		b = 6;
		System.out.println(b);

		//int name = "john"; //it gives error: incompatible types: String cannot be converted to int
		//because name variable is type of int,
		//but we try to initialize it with a string value - it is error

		//we can do print statement more meaningfull:
		System.out.println("id is: " + id); //concanetation operator
				//when + symbol is used with string
				//then it works as concatenation operator
				//it would appends the thing on its right, to the things on its left
		//in the above example, the value of variable id, 1000, 
		//will be appended to the string value on the left: "id is: "

	}
	//we write main method, otherwise we can not run it
	public static void main(String[] args) {
	    Student s = new Student();
	    //invoke the method compute:
	    //it is called as method invokation to call here:
	    s.compute(); //it prints 1000 when the program is executed
	}
	
}
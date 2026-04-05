package com.semanticsquare.basics.studentvariableKinds;

class Student {
	static int computeCount; //unique to the class
	//class variable is another name,and we access it with Student.
	//but for instance variable if we try to access the clas name. , it gives error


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
	//here instance variables will have default values
	//and will be assigned in main method for real states
	
	int id;
	//to remember: we can not assign value here after declaration with a second step,
	//can not be re-initialized directly within the class:
	// id = 1; it gives error
	//with class level, we can only declaration statements or int id = 1 ; is also possible
	String name;
	String gender;
	int age;

	long phone;
	double gpa;
	char degree;
	
	boolean international; 
	//those 2 values will be common for all students
	double tutionFees = 12000.0;
	double internationalFees = 5000.0;
	/*
	another way to declare two variables:
	double tutionFees = 12000.0, internationalFees = 5000.0;

	all the variables should be the same type and use the type once at the beginning
	or with default value:
	double tutionFees, internationalFees = 5000.0;

	but if you use this way inside method , it is local variable
	and local variables must be initialized before accesing them 
	so it gives compilation error
	because local variables do not have default values
	so before using they need to be initialized
	*/

	/*
		remember:
		we can not re-initialize instance and static variables of the class:
		int id = 100;
		id = 200;
	*/
	

	void compute() {
		computeCount = computeCount + 1;
		//local variables are declared in the method
		//they can not be accessed outside of the methodstheir scopes are only within methods
		//whereas fields-instance of static variables' scopes are entire class
		//local variables do not have default values
		//without initialize it, we can not use like this:
		// int id; sout(id) --> it gives error
		//to use or to access local variable ,it is needed to be initialized

		//re-initialized is possible:int id; id=1; is fine
		int nextId = id + 1;
		
		if(international) {
			tutionFees = tutionFees + internationalFees;
		}
		//outside of the class we need to create object 
		//but here, in the method we can directly access to the instance variables
		System.out.println("\nid is: " + id);
		System.out.println("nextId is: " + nextId);
		System.out.println("name is: " + name);
		System.out.println("gender is: " + gender);
		System.out.println("phone is: " + phone);
		System.out.println("gpa is: " + gpa);
		System.out.println("degree is: " + degree);
		System.out.println("tutionFees is: " + tutionFees);
		System.out.println("computeCount is: " + computeCount);
		
	}
	//we will initialize the state : object reference.the variable name and assign value
	//this is NOT THE NORMAL CONVENTION to initialize the state
	//norwmal way is using CONSTRUCTORS

	//inside main method we have 4 local variables:
	// 1- String[] args
	// 2- there are 3 object references of Student object
	public static void main(String[] args) {
	    Student student1 = new Student(); //Student object is created here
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
	    Student student2 = new Student(); //Student object is created here
	    student2.id = 1001;
		student2.name = "Mike";
		student2.gender = "male";
		student2.age = 21;

		student2.phone = 223_456_8899L;
		student2.gpa = 3.4;
		student2.degree = 'M';
	
		student2.international = true; 
	    student2.compute(); 

	    //each object has its own unique state

	    /*
		we want to monitor the number of times that compute method is being invoked:
		to see that first: 
			we defined a varible above: int computeCount;
			inside the compute method we are adding +1, but it will print every time 1
			because it is instance variable and specific to the object
			every compute method increments computeCount from 0, to 1

			But the real issue is this: computeCount is an instance variable (separate for each object). 
			This means:

	When student1 is created → its own computeCount starts at 0
	When student2 is created → its own computeCount starts at 0
	When student3 is created → its own computeCount starts at 0

	Each Student object has its own separate computeCount variable. 
	That’s why for student2 and student3, the count always starts from 0 and becomes 1.

	If you want to count the total number of compute() calls across all students, 
	you need to make the computeCount variable static.

			to prevent that,
			it needs to be global value
	    */
	    Student student3 = new Student(); //Student object is created here
	    student3.id = 1002;
		student3.name = "Anita";
		student3.gender = "female";
		student3.age = 20;

		student3.phone = 123_456_8899L;
		student3.gpa = 3.9;
		student3.degree = 'M';
	
		student3.international = true; 
	    student3.compute();
	    //to see the last state of computeCount: we access with Student. , not object.
	    System.out.println("Student class computeCount is: " + Student.computeCount);

	    /*

Shouldn’t it have been written as new Student().computeCount? How should I understand that it works with Student.?

Static variables and methods belong to the CLASS, not to the OBJECT!

static int computeCount;  // This variable belongs to the Student class, not to instances

So:

✅ Correct usage:

Student.computeCount  // Access via class name

⚠️ Technically works but not recommended:

student1.computeCount  // You can access it through an object, but the IDE will warn you
new Student().computeCount  // Unnecessarily creates a new object

The logic is this:
	•	computeCount is stored as a single copy in memory and is shared by all Student objects.
	•	You do not need to create an object because this variable is created when the class is loaded.
	•	Calling new Student() just to access it creates an unnecessary object, which wastes memory.

Example:

System.out.println(Student.computeCount);  // ✅ Access without creating an object
System.out.println(Math.PI);               // ✅ We don't create a Math object
System.out.println(Integer.MAX_VALUE);     // ✅ We don't create an Integer object

In short:
Static = belongs to the class → Access it using the class name!
	    */
	}
}
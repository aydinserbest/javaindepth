package com.semanticsquare.basics;

class PrimitiveTypesDemo {
    // ========== INSTANCE VARIABLES ==========
    
    // byte: -128 to 127, useful for saving memory in large arrays or file I/O
    byte age = 25;
    
    // short: -32,768 to 32,767, good for small numbers when memory matters
    short yearOfBirth = 1999;
    
    // int: -2^31 to 2^31-1, most commonly used integer type, default choice
    int salary = 50000;
    
    // long: -2^63 to 2^63-1, use 'L' suffix, needed for timestamps, large IDs
    long nationalId = 12345678901L;
    
    // float: 32-bit decimal, use 'f' suffix, less precise than double
    float height = 1.75f;
    
    // double: 64-bit decimal, default for decimals, more precise than float
    double weight = 70.5;
    
    // boolean: true/false only, used for flags, conditions, state checks
    boolean isActive = true;
    
    // char: single 16-bit Unicode character, use single quotes, stores letters/symbols
    char grade = 'A';
    
    
    // ========== STATIC VARIABLES (CLASS LEVEL) ==========
    
    // static byte: shared across all instances, useful for counters with small range
    static byte maxAttempts = 3;
    
    // static short: shared value, good for configuration limits
    static short companyFoundedYear = 2010;
    
    // static int: most common for constants, counters, shared state
    static int totalEmployees = 0;
    
    // static long: for app-wide unique IDs, timestamps
    static long appStartTime = System.currentTimeMillis();
    
    // static float: shared constants like tax rates, conversion factors
    static float taxRate = 0.18f;
    
    // static double: precise shared constants like PI, scientific values
    static double PI = 3.14159265359;
    
    // static boolean: for app-wide flags, feature toggles
    static boolean debugMode = false;
    
    // static char: shared symbols, currency signs, separators
    static char currencySymbol = '$';
    
    
    // ========== CONSTRUCTOR ==========
    
    public PrimitiveTypesDemo(byte age, short yearOfBirth, int salary) {
        this.age = age;
        this.yearOfBirth = yearOfBirth;
        this.salary = salary;
        totalEmployees++; // increment static counter
    }
    
    // Default constructor
    public PrimitiveTypesDemo() {
        totalEmployees++;
    }
    
    
    // ========== METHODS WITH LOCAL VARIABLES ==========
    
    public void calculateTax() {
        // local int: method scope only, good for calculations, loop counters
        int taxableAmount = salary - 10000;
        
        // local double: precise calculations in method scope
        double calculatedTax = taxableAmount * taxRate;
        
        // local boolean: for conditional logic within method
        boolean needsToPayTax = calculatedTax > 0;
        
        System.out.println("Calculated Tax: " + currencySymbol + calculatedTax);
        System.out.println("Needs to pay tax: " + needsToPayTax);
    }
    
    public void demonstrateLocalVariables() {
        // local byte: temporary small values in loops or counters
        byte attempts = 0;
        
        // local short: temporary medium-range values
        short daysInYear = 365;
        
        // local long: for temporary large numbers, timestamps in methods
        long currentTime = System.currentTimeMillis();
        
        // local float: temporary decimal calculations
        float bmi = (float)(weight / (height * height));
        
        // local char: for character processing, parsing
        char firstInitial = 'J';
        
        System.out.println("BMI: " + bmi);
        System.out.println("First Initial: " + firstInitial);
        System.out.println("Days in year: " + daysInYear);
    }
    
    public void displayInfo() {
        System.out.println("\n--- Employee Information ---");
        System.out.println("Age: " + age);
        System.out.println("Year of Birth: " + yearOfBirth);
        System.out.println("Salary: " + currencySymbol + salary);
        System.out.println("National ID: " + nationalId);
        System.out.println("Height: " + height + "m");
        System.out.println("Weight: " + weight + "kg");
        System.out.println("Is Active: " + isActive);
        System.out.println("Grade: " + grade);
    }
    
    public static void displayStaticInfo() {
        System.out.println("\n--- Company Information ---");
        System.out.println("Max Attempts: " + maxAttempts);
        System.out.println("Founded Year: " + companyFoundedYear);
        System.out.println("Total Employees: " + totalEmployees);
        System.out.println("App Start Time: " + appStartTime);
        System.out.println("Tax Rate: " + (taxRate * 100) + "%");
        System.out.println("PI Value: " + PI);
        System.out.println("Debug Mode: " + debugMode);
        System.out.println("Currency Symbol: " + currencySymbol);
    }
    
    
    // ========== MAIN METHOD ==========
    
    public static void main(String[] args) {
        System.out.println("=== ACCESSING STATIC VARIABLES (WITHOUT INSTANCE) ===");
        // Static variables: access directly via class name
        System.out.println("Tax Rate: " + PrimitiveTypesDemo.taxRate);
        System.out.println("Currency: " + PrimitiveTypesDemo.currencySymbol);
        System.out.println("Debug Mode: " + PrimitiveTypesDemo.debugMode);
        
        // Call static method
        PrimitiveTypesDemo.displayStaticInfo();
        
        
        System.out.println("\n\n=== CREATING INSTANCES AND ACCESSING INSTANCE VARIABLES ===");
        
        // Create first instance
        PrimitiveTypesDemo employee1 = new PrimitiveTypesDemo();
        employee1.age = 30;
        employee1.yearOfBirth = 1996;
        employee1.salary = 60000;
        employee1.nationalId = 98765432101L;
        employee1.height = 1.80f;
        employee1.weight = 75.5;
        employee1.isActive = true;
        employee1.grade = 'B';
        
        // Access instance variables through object
        employee1.displayInfo();
        employee1.calculateTax();
        employee1.demonstrateLocalVariables();
        
        
        System.out.println("\n\n=== CREATING SECOND INSTANCE ===");
        
        // Create second instance with constructor
        PrimitiveTypesDemo employee2 = new PrimitiveTypesDemo((byte)28, (short)1998, 55000);
        employee2.nationalId = 11122233344L;
        employee2.height = 1.65f;
        employee2.weight = 60.0;
        employee2.isActive = false;
        employee2.grade = 'C';
        
        employee2.displayInfo();
        employee2.calculateTax();
        
        
        System.out.println("\n\n=== STATIC VARIABLE SHARED ACROSS INSTANCES ===");
        System.out.println("Total Employees (accessed from class): " + PrimitiveTypesDemo.totalEmployees);
        System.out.println("Total Employees (accessed from employee1): " + employee1.totalEmployees);
        System.out.println("Total Employees (accessed from employee2): " + employee2.totalEmployees);
        // Note: All show same value because static variables are shared!
        
        
        System.out.println("\n\n=== LOCAL VARIABLES DEMONSTRATION ===");
        // Local variables exist only within this block
        {
            byte localByte = 10; // dies after this block
            int localInt = 100; // dies after this block
            boolean localBoolean = true; // dies after this block
            
            System.out.println("Local byte: " + localByte);
            System.out.println("Local int: " + localInt);
            System.out.println("Local boolean: " + localBoolean);
        }
        // localByte, localInt, localBoolean are no longer accessible here!
        
        
        System.out.println("\n\n=== PRIMITIVE TYPE RANGES AND DEFAULTS ===");
        byte defaultByte = 0;       // default: 0
        short defaultShort = 0;     // default: 0
        int defaultInt = 0;         // default: 0
        long defaultLong = 0L;      // default: 0L
        float defaultFloat = 0.0f;  // default: 0.0f
        double defaultDouble = 0.0; // default: 0.0
        boolean defaultBoolean = false; // default: false
        char defaultChar = '\u0000';    // default: '\u0000' (null character)
        
        System.out.println("byte range: -128 to 127");
        System.out.println("short range: -32,768 to 32,767");
        System.out.println("int range: -2,147,483,648 to 2,147,483,647");
        System.out.println("long range: -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807");
        System.out.println("float: ~6-7 decimal digits precision");
        System.out.println("double: ~15 decimal digits precision");
        System.out.println("boolean: true or false");
        System.out.println("char: 0 to 65,535 (Unicode characters)");
    }
}
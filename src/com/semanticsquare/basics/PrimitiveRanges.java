package com.semanticsquare.basics;

class PrimitiveRanges {
	public static void main(String[] args) {
        // BYTE
        byte byteMin = Byte.MIN_VALUE;
        byte byteMax = Byte.MAX_VALUE;
        System.out.println("Byte MIN: " + byteMin);
        System.out.println("Byte MAX: " + byteMax);
        // 8-bit signed: -128 to 127 (toplam 256 değer)
        
        System.out.println();
        
        // SHORT
        short shortMin = Short.MIN_VALUE;
        short shortMax = Short.MAX_VALUE;
        System.out.println("Short MIN: " + shortMin);
        System.out.println("Short MAX: " + shortMax);
        // 16-bit signed: -32,768 to 32,767 (toplam 65,536 değer)
        
        System.out.println();
        
        // INT
        int intMin = Integer.MIN_VALUE;
        int intMax = Integer.MAX_VALUE;
        System.out.println("Int MIN: " + intMin);
        System.out.println("Int MAX: " + intMax);
        // 32-bit signed: -2,147,483,648 to 2,147,483,647 (±2 milyar)
        
        System.out.println();
        
        // LONG
        long longMin = Long.MIN_VALUE;
        long longMax = Long.MAX_VALUE;
        System.out.println("Long MIN: " + longMin);
        System.out.println("Long MAX: " + longMax);
        // 64-bit signed: -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807 (±9 kentilyon)
        
        System.out.println();
        
        // FLOAT
        float floatMin = Float.MIN_VALUE;
        float floatMax = Float.MAX_VALUE;
        System.out.println("Float MIN: " + floatMin);
        System.out.println("Float MAX: " + floatMax);
        // 32-bit IEEE 754: MIN_VALUE en küçük POZİTİF değer (1.4E-45), MAX ise 3.4E38
        // NOT: En küçük negatif için -Float.MAX_VALUE kullanın
        
        System.out.println();
        
        // DOUBLE
        double doubleMin = Double.MIN_VALUE;
        double doubleMax = Double.MAX_VALUE;
        System.out.println("Double MIN: " + doubleMin);
        System.out.println("Double MAX: " + doubleMax);
        // 64-bit IEEE 754: MIN_VALUE en küçük POZİTİF değer (4.9E-324), MAX ise 1.7E308
        // NOT: En küçük negatif için -Double.MAX_VALUE kullanın
        
        System.out.println();
        
        // CHAR
        char charMin = Character.MIN_VALUE;
        char charMax = Character.MAX_VALUE;
        System.out.println("Char MIN: " + (int)charMin);
        System.out.println("Char MAX: " + (int)charMax);
        // 16-bit unsigned: 0 to 65,535 (Unicode karakterler için)
        // NOT: Char UNSIGNED'dır, negatif değer alamaz!
    }

}
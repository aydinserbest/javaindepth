package com.semanticsquare.basics.examples;

public class StatementExamples {
    /*
    Java'da if, for, while gibi statement (ifade/deyim) türleri yalnızca bir metodun içinde çalışabilir.
    Sınıf gövdesine doğrudan yazılamazlar.
    aşağıdaki kod error verir - unexpected token-

    if (true) {
        System.out.println("This is an if statement.");
    }
         Doğru kullanım için if statement'ı bir metodun içine yerleştirmeliyiz.


     */
    /*

   Metod çağrısı, if, for, while gibi control flow statements → mutlaka bir metodun içine yazılmalı
    exampleMethod(); // Bu da error verir -
    Sorun aynı: Metod çağrısı da tıpkı if gibi doğrudan class body'ye yazılmış. Bu Java'da yasak!
    */

    public void exampleMethod() {
        if (true) {
            System.out.println("This is an if statement inside a method.");
        }
    }
    //declaration statement class body'e yazılabilir, çünkü bu bir field tanımı
    static int count = 25; // Bu bir field tanımı, class body'ye yazılabilir

    //count = 35; // Bu bir expression statement, class body'ye yazılamaz, error verir
    //re-assign yapamayız, çünkü class body'ye yazılamaz
    //ama main vb. bir metodun içine yazarsak, o zaman geçerli olur:
    public static void main(String[] args) {
        count = 45;
        System.out.println("Count: " + count); // Bu, main metodunun içinde olduğu için geçerli bir ifadedir
    }
}
/*
Kural Özeti
Class body'ye sadece şunlar yazılabilir:
✅ Alan (field) tanımları → int x = 5; field declarations
✅ Metod tanımları → public void foo() { ... } method declarations
✅ Constructor tanımları - constructor declarations
✅ İç sınıf tanımları
Metod çağrısı, if, for, while gibi her şey → mutlaka bir metodun içine! 🎯
 */

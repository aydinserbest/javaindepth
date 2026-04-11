# Java Arrays: Default Values Kısa Rehber

Bu not, `BasicArrays.java` içindeki `int[] scores = new int[5];` örneğini temel alır.

---

## 1) Array Nedir?

- Array, aynı veri tipinden birden fazla değeri tek yapıda tutar.
- Örnek tanım:

```java
int[] scores;
```

---

## 2) Array Oluşturmanın 3 Yolu

- Boyut vererek:

```java
int[] scores = new int[5];
```

- Değerleri doğrudan vererek:

```java
int[] scores = {70, 80, 90, 85, 95};
```

- `new` ile açık yazım:

```java
int[] scores = new int[]{70, 80, 90, 85, 95};
```

---

## 3) Default Value Nedir?

- Default value, Java'nın otomatik verdiği başlangıç değeridir.
- `int[] scores = new int[5];` yazdığında her eleman başlangıçta `0` olur.

Örnek görünüm:

```text
[0, 0, 0, 0, 0]
```

### Önemli ayrım

- `scores` → array nesnesini gösteren bir **reference**'tır.
- `scores[0]`, `scores[1]`, ... → array'in içindeki **elemanlar**dır.
- Default value konusu burada elemanlar için geçerlidir.

---

## 4) Primitive Type Default Values

| Primitive Type | Default Value |
|---|---|
| `byte` | `0` |
| `short` | `0` |
| `int` | `0` |
| `long` | `0L` |
| `float` | `0.0f` |
| `double` | `0.0d` |
| `char` | `'\\u0000'` |
| `boolean` | `false` |

Kısa örnekler:

- `new int[3]` → `[0, 0, 0]`
- `new boolean[3]` → `[false, false, false]`
- `new double[3]` → `[0.0, 0.0, 0.0]`

Reference type'lar için default değer `null`'dır:

```java
String[] names = new String[3];
```

```text
[null, null, null]
```

---

## 5) Default Value Her Yerde Geçerli Değil

Java, bazı değişkenlere otomatik başlangıç değeri verir, bazılarına vermez.

---

### ✅ Otomatik default value alan yerler

#### 1. Instance variables (nesne değişkenleri)

Bir sınıfın içinde, metodun dışında tanımlanan değişkenlerdir.

```java
public class Student {
    int age;       // otomatik olarak 0
    String name;   // otomatik olarak null
    boolean pass;  // otomatik olarak false
}
```

#### 2. Static variables (sınıf değişkenleri)

`static` anahtar kelimesiyle tanımlanan değişkenlerdir.

```java
public class Counter {
    static int count; // otomatik olarak 0
}
```

#### 3. Array elemanları

Array oluşturulduğunda her eleman otomatik default değer alır.

```java
int[] scores = new int[5]; // her eleman otomatik olarak 0
```

---

### ❌ Otomatik default value almayan yer: Local variables

Bir metodun içinde tanımlanan değişkenlerdir.  
Java bunlara **otomatik değer vermez**.  
Kullanmadan önce **mutlaka elle değer atamalısın**.

```java
public void hesapla() {
    int toplam;                       // ❌ henüz değer yok
    System.out.println(toplam);       // compile error: variable might not have been initialized
}
```

Düzeltmek için başlangıç değeri ver:

```java
public void hesapla() {
    int toplam = 0;                   // ✅ değer verildi
    System.out.println(toplam);       // çalışır
}
```

### Neden böyle?

- Instance ve static değişkenler nesne veya sınıf oluşturulurken bellekte yer alır, Java onları güvenli bir başlangıç değeriyle doldurur.
- Local variable'lar ise yalnızca metod çağrıldığında geçici olarak oluşturulur. Java, "bu değişkeni kullanmadan önce değer atandı mı?" kontrolünü sana bırakır. Atamamışsan **derleme hatası** verir.

---

## 6) IDE Uyarısı: "Contents of array are read, but never written to"

Bu uyarı şu anlama gelir:

- Dizi oluşturulmuş
- Elemanlar okunmuş
- Ama elemanlara hiç değer yazılmamış

Örnek:

```java
int[] scores = new int[5];
System.out.println(scores[0]);
```

Bu hata değil, warning'dir.

- Eğitim amaçlı default değer göstermede normaldir.
- Uyarıyı kaldırmak için elemanlara değer ata:

```java
int[] scores = new int[5];
scores[0] = 70;
scores[1] = 80;
scores[2] = 90;
scores[3] = 85;
scores[4] = 95;
```

---

## 7) Diziyi Yazdırmanın Temiz Yolları

### 7.1 Tek tek yazdırma

```java
System.out.println("Midterm-1: " + scores[0]);
System.out.println("Midterm-2: " + scores[1]);
System.out.println("Midterm-3: " + scores[2]);
System.out.println("Final: " + scores[3]);
System.out.println("Project: " + scores[4]);
```

- Çalışır ama tekrar fazladır.

### 7.2 Normal `for` ile yazdırma

```java
for (int i = 0; i < scores.length; i++) {
    System.out.println("Score[" + i + "]: " + scores[i]);
}
```

- Daha kısa
- Daha bakımı kolay
- Dizi boyutu değişse de çalışır

### 7.3 Etiketle yazdırma

```java
String[] examNames = {"Midterm-1", "Midterm-2", "Midterm-3", "Final", "Project"};

for (int i = 0; i < scores.length; i++) {
    System.out.println(examNames[i] + ": " + scores[i]);
}
```

### 7.4 `for-each` ile yazdırma

```java
for (int score : scores) {
    System.out.println(score);
}
```

- Sadece eleman değerlerini yazdırmak için iyidir.
- Index vermez.

---

## 8) `for` vs `for-each` Kısa Karar Rehberi

- `examNames[i]` gibi index lazımsa → **normal `for`**
- Sadece değerleri dolaşacaksan → **`for-each`**

---

## 9) Kısa Özet

- `int[] scores = new int[5];` → 5 elemanlı bir `int` dizisi oluşturur.
- Her eleman başlangıçta `0` olur.
- Primitive type'ların default değeri vardır.
- Reference type'ların default değeri `null`'dır.
- Array elemanları otomatik initialize edilir, local variable'lar edilmez.
- Yazdırma için index gereksinimine göre `for` veya `for-each` seçilir.

---

## 10) Mini Örnek

```java
public class BasicArrays {

    public static void main(String[] args) {
        arrays();
    }

    private static void arrays() {
        System.out.println("\\nArrays:");

        int[] scores = new int[5];
        String[] examNames = {"Midterm-1", "Midterm-2", "Midterm-3", "Final", "Project"};

        for (int i = 0; i < scores.length; i++) {
            System.out.println(examNames[i] + ": " + scores[i]);
        }
    }
}
```

Beklenen çıktı:

```text
Arrays:
Midterm-1: 0
Midterm-2: 0
Midterm-3: 0
Final: 0
Project: 0
```

# Array Initialization: Elle Atama vs For Loop

> "If you have 20-50 elements to initialize, you should use a for loop."

---

## 1) Problem: Elle Atama (Çok Elemanlı Array)

Az elemanlı array'lerde elle atama makuldür:

```java
int[] scores = new int[5];
scores[0] = 85;
scores[1] = 90;
scores[2] = 78;
scores[3] = 92;
scores[4] = 88;
```

Ama 20 elemanlı bir array için aynı yöntemi kullanırsan:

```java
int[] scores = new int[20];
scores[0]  = 85;
scores[1]  = 90;
scores[2]  = 78;
scores[3]  = 92;
scores[4]  = 88;
scores[5]  = 76;
scores[6]  = 95;
scores[7]  = 83;
scores[8]  = 71;
scores[9]  = 89;
scores[10] = 94;
scores[11] = 67;
scores[12] = 88;
scores[13] = 79;
scores[14] = 91;
scores[15] = 85;
scores[16] = 72;
scores[17] = 96;
scores[18] = 80;
scores[19] = 87;
```

### Sorunlar

- Çok uzun, çok tekrarlı
- Index'i yanlış yazma riski yüksek (`scores[11]` yerine `scores[12]` gibi)
- Boyut değişirse her satırı tek tek düzeltmek gerekir
- 50 eleman olsa 50 satır kod yazar

---

## 2) Çözüm: `for` Loop ile Initialize

### 2.1 Aynı değerle doldurma

Tüm elemanlara sabit bir değer atamak için:

```java
int[] scores = new int[20];

for (int i = 0; i < scores.length; i++) {
    scores[i] = 50; // her eleman 50 olur
}

System.out.println(scores[0]);   // 50
System.out.println(scores[10]);  // 50
System.out.println(scores[19]);  // 50
```

---

### 2.2 Index'e göre değer atama

Her elemanı index numarasına göre hesaplanmış bir değerle doldurmak:

```java
int[] scores = new int[20];

for (int i = 0; i < scores.length; i++) {
    scores[i] = (i + 1) * 5; // 5, 10, 15, 20, ...
}

// scores[0]  = 5
// scores[1]  = 10
// scores[2]  = 15
// ...
// scores[19] = 100
```

---

### 2.3 Başka bir kaynaktan değer kopyalama

Değerler dışarıdan geliyorsa:

```java
int[] scores   = new int[5];
int[] inputValues = {85, 90, 78, 92, 88};

for (int i = 0; i < scores.length; i++) {
    scores[i] = inputValues[i];
}
```

---

## 3) Boyut Değişirse Ne Olur?

### Elle atamada

20 elemandan 30 elemana geçmek için 10 satır daha eklemek ve her birini elle yazmak gerekir.

### `for` loop'ta

Sadece **bir yeri** değiştirmek yeterlidir:

```java
int[] scores = new int[30]; // sadece burayı değiştirdin

for (int i = 0; i < scores.length; i++) { // scores.length otomatik 30 olur
    scores[i] = 50;
}
```

---

## 4) Ne Zaman Hangisi?

| Durum | Öneri |
|---|---|
| 2-5 eleman, değerler bellidir | `{85, 90, 78}` literal yazım |
| 20-50 eleman | `for` loop |
| Değerler hesaplanarak bulunuyorsa | `for` loop |
| Değerler kullanıcıdan / dış kaynaktan geliyorsa | `for` loop |
| Boyut sonradan değişebilirse | `for` loop |

---

## 5) Özet Karşılaştırma

| | Elle atama | `for` loop |
|---|---|---|
| 5 eleman | ✅ makul | ✅ iyi |
| 20 eleman | ⚠️ uzun ve tekrarlı | ✅ temiz |
| 50 eleman | ❌ pratik değil | ✅ tek yapı |
| Boyut değişirse | ❌ her satırı düzelt | ✅ sadece bir yeri değiştir |
| Index hatası riski | ❌ yüksek | ✅ düşük |

---

## 6) Mini Örnek: 20 Elemanlı Array

```java
public class BasicArrays {

    public static void main(String[] args) {
        int[] scores = new int[20];

        // for loop ile initialize
        for (int i = 0; i < scores.length; i++) {
            scores[i] = (i + 1) * 5;
        }

        // for loop ile yazdırma
        for (int i = 0; i < scores.length; i++) {
            System.out.println("Score[" + i + "]: " + scores[i]);
        }
    }
}
```

Beklenen çıktı:

```text
Score[0]: 5
Score[1]: 10
Score[2]: 15
Score[3]: 20
Score[4]: 25
Score[5]: 30
Score[6]: 35
Score[7]: 40
Score[8]: 45
Score[9]: 50
Score[10]: 55
Score[11]: 60
Score[12]: 65
Score[13]: 70
Score[14]: 75
Score[15]: 80
Score[16]: 85
Score[17]: 90
Score[18]: 95
Score[19]: 100
```


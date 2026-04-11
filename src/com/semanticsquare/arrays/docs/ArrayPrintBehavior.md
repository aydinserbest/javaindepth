# Array Yazdırma: `[I@7b23ec81` Ne Demek?

---

## 1) Problem

```java
int[] scores = {85, 90, 78, 92, 88};
System.out.println(scores);
```

Beklenen çıktı:

```text
[85, 90, 78, 92, 88]
```

Gerçek çıktı:

```text
[I@7b23ec81
```

---

## 2) Bu Çıktı Ne Anlama Geliyor?

```text
[I@7b23ec81
│││ └──────────── bellek adresi (hexadecimal)
││└────────────── @ ayraç
│└─────────────── I = int türü
└──────────────── [ = bu bir array
```

| Parça | Anlamı |
|---|---|
| `[` | Bu bir array nesnesidir |
| `I` | Elemanların tipi `int`'tir |
| `@` | Ayraç |
| `7b23ec81` | Nesnenin bellekteki adresi (hashcode, hex) |

---

## 3) Neden Böyle Oluyor?

Java'da array'ler birer **nesnedir**.  
`println` bir nesneyi yazdırırken o nesnenin `toString()` metodunu çağırır.

Ama `int[]` tipi `toString()` metodunu **override etmez** — yani içeriği gösterecek şekilde yazılmamıştır.  
Bu yüzden `Object` sınıfının varsayılan `toString()`'i devreye girer:

```text
[tür kodu]@[hashcode]
```

Bu çıktı elemanları değil, array'in **bellekteki kimliğini** gösterir.

---

## 4) Diğer Tip Kodları — Tüm Array Tipleri Aynı Davranır mı?

**Evet.** Hangi tipte array olursa olsun hiçbiri `toString()`'i override etmez.  
`println` ile doğrudan yazdırınca hepsinde bellek adresi görürsün.

```java
int[]     intArr    = {1, 2, 3};
double[]  doubleArr = {1.1, 2.2, 3.3};
boolean[] boolArr   = {true, false, true};
char[]    charArr   = {'a', 'b', 'c'};
String[]  strArr    = {"Ali", "Veli", "Ayşe"};

System.out.println(intArr);     // [I@7b23ec81
System.out.println(doubleArr);  // [D@6d06d69c
System.out.println(boolArr);    // [Z@7852e922
System.out.println(charArr);    // abc          ← FARKLI DAVRANIYOR!
System.out.println(strArr);     // [Ljava.lang.String;@4e25154f
```

### Tüm Tipler İçin Çıktı Tablosu

| Array tipi | `println` çıktısı | Not |
|---|---|---|
| `int[]` | `[I@7b23ec81` | bellek adresi |
| `double[]` | `[D@6d06d69c` | bellek adresi |
| `boolean[]` | `[Z@7852e922` | bellek adresi |
| `long[]` | `[J@4e25154f` | bellek adresi |
| `String[]` | `[Ljava.lang.String;@...` | bellek adresi |
| `char[]` | `abc` | ✅ elemanları yazar — istisna! |

---

### ⚠️ `char[]` İstisnası

`char[]` tipinde `println` elemanları **doğrudan** yazdırır, bellek adresi vermez:

```java
char[] charArr = {'a', 'b', 'c'};
System.out.println(charArr); // abc
```

**Neden?**  
`PrintStream.println()` metodu, `char[]` için özel bir **overload** (aşırı yükleme) içerir.  
Java bu tip için ayrı bir davranış tanımlamıştır.  
Diğer tüm tipler için böyle bir özel overload **yoktur**.

---

## 5) Elemanları Doğru Yazdırma Yolları

### Yol 1 — `Arrays.toString()` (en kısa ve temiz)

```java
import java.util.Arrays;

int[] scores = {85, 90, 78, 92, 88};
System.out.println(Arrays.toString(scores));
```

Çıktı:

```text
[85, 90, 78, 92, 88]
```

---

### Yol 2 — Normal `for` loop

```java
for (int i = 0; i < scores.length; i++) {
    System.out.println("scores[" + i + "] = " + scores[i]);
}
```

Çıktı:

```text
scores[0] = 85
scores[1] = 90
scores[2] = 78
scores[3] = 92
scores[4] = 88
```

---

### Yol 3 — `for-each`

```java
for (int score : scores) {
    System.out.println(score);
}
```

Çıktı:

```text
85
90
78
92
88
```

---

## 6) Karşılaştırma

| Yöntem | Çıktı | Ne zaman tercih edilir? |
|---|---|---|
| `println(scores)` | `[I@7b23ec81` | ❌ elemanları göstermez |
| `Arrays.toString(scores)` | `[85, 90, 78, 92, 88]` | ✅ hızlı kontrol için |
| `for` loop | her eleman ayrı satırda | ✅ index'e göre işlem yapılacaksa |
| `for-each` | her eleman ayrı satırda | ✅ sadece değerleri görmek için |

---

## 7) Kısa Özet

- `System.out.println(scores)` → array **nesnesinin bellek adresini** yazdırır
- Bu çıktı elemanlar değil, nesnenin **JVM'deki kimliğidir**
- Sebebi: hiçbir array tipi `toString()` metodunu override etmez
- **Tek istisna `char[]`** — `println` bunu özel olarak ele alır ve elemanları yazar
- Diğer tiplerde elemanları görmek için → `Arrays.toString()`, `for` veya `for-each` kullan


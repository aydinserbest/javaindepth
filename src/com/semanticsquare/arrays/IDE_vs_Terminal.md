# IDE vs Terminal: Compile Error'lar Nasıl Farklı Görünür?

Bu not, `BasicArrays.java` içindeki `scores[1] = 100L;` örneğini temel alarak
IntelliJ ve terminal (javac/java) arasındaki farkı açıklar.

---

## 1) Java Kodunun Çalışma Süreci

Bir Java dosyası çalışmadan önce iki bağımsız aşamadan geçer:

```
.java dosyası  →  [javac]  →  .class dosyası  →  [java / JVM]  →  çıktı
     ↑                ↑               ↑                  ↑
  kaynak kodu     derleme         byte code          çalıştırma
```

| Aşama | Araç | Görevi |
|---|---|---|
| **Derleme** | `javac` | `.java` → `.class` dönüşümü, tip ve sözdizimi hatalarını yakalar |
| **Çalıştırma** | `java` | `.class` dosyasını JVM'de koşturur, runtime hatalarını yakalar |

> Bu iki aşama birbirinden tamamen bağımsızdır.  
> Derleme hatalıysa `.class` oluşmaz, `java` komutu çalışamaz.

---

## 2) Compile-Time Error Nedir?

Derleme sırasında `javac` tarafından yakalanan hatalardır.  
Program hiç çalışmaz, `.class` dosyası üretilmez.

**Örnekler:**
- Yanlış tip ataması (`long` → `int[]`)
- Tanımlanmamış değişken kullanımı
- Eksik parantez veya noktalı virgül

**Runtime error ile farkı:**
- Compile-time error → derleme sırasında, program çalışmadan önce
- Runtime error → program çalışırken (örn: `ArrayIndexOutOfBoundsException`)

---

## 3) Senaryo: Text Editör + Terminal

`BasicArrays.java` içindeki şu satırı düşün:

```java
scores[1] = 100L; // long → int ataması, hata verir
```

Bu kodu bir **text editörde** (Notepad, VS Code vb.) yazdın ve kaydettiysen,
dosyayı kaydettiğin anda **hiçbir uyarı görmezsin**.

---

### 3.1 Derleme Adımı

Terminalde şu komutu çalıştırırsın:

```bash
javac BasicArrays.java
```

Terminal şu çıktıyı verir:

```text
BasicArrays.java:55: error: incompatible types: possible lossy conversion from long to int
        scores[1] = 100L;
                    ^
1 error
```

- `.class` dosyası **oluşmaz**
- `java` komutunu **çalıştıramazsın**

---

### 3.2 Çalıştırma Adımı (hata giderilirse)

Hatalı satırı düzelttikten sonra:

```bash
javac BasicArrays.java
```

```text
(hata yok, .class dosyası oluştu)
```

```bash
java com.semanticsquare.arrays.BasicArrays
```

```text

Arrays:
Midterm-1: 0
Midterm-2: 0
...
```

---

### 3.3 Özet: Text Editör + Terminal Akışı

```
kod yaz (hata görmezsin)
    ↓
javac çalıştır
    ↓
hata varsa → terminal'de hata mesajı, .class oluşmaz
    ↓
hatayı düzelt → tekrar javac
    ↓
hata yoksa → java ile çalıştır → çıktı
```

---

## 4) Senaryo: IntelliJ IDEA

Aynı hatalı satırı IntelliJ'de yazarken:

```java
scores[1] = 100L; // yazarken anında kırmızı alt çizgi görünür
```

- Satırın altı **kırmızıyla** çizilir
- Üzerine gelince şu mesaj belirir:

```text
Incompatible types. Required int, found long.
```

- `javac` komutunu hiç çalıştırmana gerek kalmaz
- Hatayı **yazarken, anında** görürsün

---

### 4.1 IntelliJ Bunu Nasıl Yapıyor?

IntelliJ arka planda sürekli bir **incremental compiler / static analyzer** çalıştırır.

```
sen yazarsın
    ↓
IntelliJ arka planda kodu analiz eder (her tuş vuruşunda)
    ↓
javac'ın yaptığı tip ve sözdizimi kontrolünü gerçek zamanlı uygular
    ↓
hata varsa anında kırmızı çizer, mesaj gösterir
```

Buna **static analysis** denir.  
`javac`'ın tam derleme yapmasını beklemeden hataları tespit eder.

---

## 5) Karşılaştırma: IDE vs Terminal

| | Text Editör + Terminal | IntelliJ IDEA |
|---|---|---|
| Hatayı ne zaman görürsün? | `javac` çalıştırınca | Yazarken, anında |
| Hata gösterme mekanizması | `javac` derleyicisi | Dahili static analyzer |
| `.class` dosyası | Hata varsa oluşmaz | IDE ayrıca yönetir |
| Hata mesajı nerede? | Terminal çıktısında | Editörde kırmızı çizgi + tooltip |
| Çalıştırabilir misin? | Hata varsa `java` komutu çalışmaz | Run butonu uyarı verse de zorla çalıştırabilirsin |

---

## 6) Hangi Hatalar Nerede Yakalanır?

### Compile-time error → `javac` aşamasında yakalanır

```java
scores[1] = 100L;   // ❌ long → int, incompatible types
int x;
System.out.println(x); // ❌ variable might not have been initialized
```

### Runtime error → `java` (JVM) aşamasında yakalanır

```java
int[] scores = new int[5];
System.out.println(scores[10]); // ❌ ArrayIndexOutOfBoundsException
                                 // derlenir ama çalışırken patlar
```

### IntelliJ her ikisini de önceden uyarır

IntelliJ; compile-time hataları anında, bazı runtime hatalarını da (örn: array erişimi)
analiz ederek önceden uyarabilir.

---

## 7) Kısa Özet

- Java kodu önce **derlenir** (`javac`), sonra **çalıştırılır** (`java`)
- **Compile-time error**: `javac` sırasında yakalanır, `.class` oluşmaz
- **Text editör**: hata yoktur, `javac` çalıştırınca öğrenirsin
- **IntelliJ**: arka planda static analysis yaparak hatayı **anında** gösterir
- Fark yalnızca **ne zaman öğrendiğin** meselesidir; hatanın kendisi her iki durumda da aynıdır


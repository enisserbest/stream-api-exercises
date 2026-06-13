# Stream API Exercises

## Türkçe

Java Stream API pratiği için Spring Boot tabanlı alıştırma projesi. Her egzersizde geleneksel (for-loop) çözüm referans olarak verilir; sen Stream API ile aynı sonucu üretmelisin.

### Teknolojiler

- Java 24
- Spring Boot 3.3.5
- Spring Data JPA
- H2 (in-memory veritabanı)
- JUnit 5 + AssertJ

### Kurulum

```bash
git clone https://github.com/enisserbest/stream-api-exercises.git
cd stream-api-exercises
```

IntelliJ IDEA'da projeyi aç; Maven bağımlılıkları otomatik indirilir.

### Nasıl çalışır?

1. `src/test/java/com/example/streamapi/StreamExercisesTest.java` dosyasını aç.
2. Her testte `// TODO: Stream API ile yaz` satırının altına çözümünü yaz.
3. Testleri çalıştır; `assertThat` ile referans çözümle karşılaştırılır.

```bash
mvn test
```

Tek bir egzersiz için:

```bash
mvn test -Dtest=StreamExercisesTest#exercise1_booksWithPriceOver100
```

### Veri modeli

| Entity   | Alanlar                                      |
|----------|----------------------------------------------|
| Customer | id, name, tier                               |
| Product  | id, name, category, price                    |
| Order    | id, status, orderDate, customer, products    |

Örnek veriler `src/main/resources/data.sql` dosyasında.

### Egzersizler

| # | Konu | Stream kavramları |
|---|------|-------------------|
| 1 | "Books" kategorisinde fiyatı 100'den yüksek ürünler | filter |
| 2 | "Baby" kategorisinde ürünü olan siparişler | filter, anyMatch |
| 3 | "Toys" ürünlerine %10 indirim (yeni nesne) | filter, map |
| 4 | Tier-2 müşterilerin Şubat–Nisan 2021 siparişlerindeki tekrarsız ürünler | filter, flatMap, distinct |
| 5 | "Books" kategorisindeki en ucuz ürün | min |
| 6 | En son verilen 3 sipariş | sorted, limit |
| 7 | 15-Mar-2021 siparişlerini logla, ürünleri döndür | peek, flatMap |
| 8 | Şubat 2021 siparişlerinin toplam tutarı | mapToDouble, sum |
| 9 | 14-Mar-2021 siparişlerinin ortalama tutarı | mapToDouble, average |
| 10 | "Books" kategorisi istatistikleri | summaryStatistics |
| 11 | Sipariş id → ürün sayısı map'i | Collectors.toMap |
| 12 | Müşteriye göre sipariş gruplama | Collectors.groupingBy |
| 13 | Her siparişin toplam ürün tutarı | toMap + iç stream |
| 14 | Kategoriye göre ürün adları | groupingBy + mapping |
| 15 | Kategoriye göre en pahalı ürün | groupingBy + maxBy |

### İpuçları

- `productRepo.findAll()`, `orderRepo.findAll()` ve `customerRepo.findAll()` ile veriye eriş.
- Referans çözümü silme; sadece `result = null` satırını Stream API ile doldur.
- Egzersiz 3'te orijinal `Product` nesnelerini değiştirme; yeni nesne oluştur.

---

## English

A Spring Boot practice project for learning the Java Stream API. Each exercise includes a traditional (for-loop) solution as a reference; your job is to produce the same result using the Stream API.

### Tech Stack

- Java 24
- Spring Boot 3.3.5
- Spring Data JPA
- H2 (in-memory database)
- JUnit 5 + AssertJ

### Setup

```bash
git clone https://github.com/enisserbest/stream-api-exercises.git
cd stream-api-exercises
```

Open the project in IntelliJ IDEA; Maven dependencies are downloaded automatically.

### How It Works

1. Open `src/test/java/com/example/streamapi/StreamExercisesTest.java`.
2. Under each `// TODO: Stream API ile yaz` comment, write your Stream API solution.
3. Run the tests; results are compared against the reference solution via `assertThat`.

```bash
mvn test
```

Run a single exercise:

```bash
mvn test -Dtest=StreamExercisesTest#exercise1_booksWithPriceOver100
```

### Data Model

| Entity   | Fields                                       |
|----------|----------------------------------------------|
| Customer | id, name, tier                               |
| Product  | id, name, category, price                    |
| Order    | id, status, orderDate, customer, products    |

Sample data is in `src/main/resources/data.sql`.

### Exercises

| # | Topic | Stream concepts |
|---|-------|-----------------|
| 1 | Products in "Books" category with price over 100 | filter |
| 2 | Orders containing a "Baby" category product | filter, anyMatch |
| 3 | Apply 10% discount to "Toys" products (return new objects) | filter, map |
| 4 | Distinct products from tier-2 customers' orders between Feb–Apr 2021 | filter, flatMap, distinct |
| 5 | Cheapest product in "Books" category | min |
| 6 | Three most recent orders | sorted, limit |
| 7 | Log orders from 15-Mar-2021, return their products | peek, flatMap |
| 8 | Total sum of all orders in February 2021 | mapToDouble, sum |
| 9 | Average order total on 14-Mar-2021 | mapToDouble, average |
| 10 | Statistics for "Books" category products | summaryStatistics |
| 11 | Order id → product count map | Collectors.toMap |
| 12 | Group orders by customer | Collectors.groupingBy |
| 13 | Total product sum per order | toMap + inner stream |
| 14 | Product names grouped by category | groupingBy + mapping |
| 15 | Most expensive product per category | groupingBy + maxBy |

### Tips

- Access data via `productRepo.findAll()`, `orderRepo.findAll()`, and `customerRepo.findAll()`.
- Do not remove the reference solution; only fill in the `result = null` line with your Stream API code.
- In exercise 3, do not mutate the original `Product` objects; create new ones.

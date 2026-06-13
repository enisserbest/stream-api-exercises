package com.example.streamapi;

import com.example.streamapi.model.Customer;
import com.example.streamapi.model.Order;
import com.example.streamapi.model.Product;
import com.example.streamapi.repository.CustomerRepository;
import com.example.streamapi.repository.OrderRepository;
import com.example.streamapi.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

@SpringBootTest
class StreamExercisesTest {

    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private CustomerRepository customerRepo;

    // Exercise 1 — "Books" kategorisindeki fiyatı 100'den yüksek ürünleri listele
    @Test
    void exercise1_booksWithPriceOver100() {

        // Geleneksel yol (referans)
        List<Product> expected = new ArrayList<>();
        for (Product p : productRepo.findAll()) {
            if ("Books".equals(p.getCategory()) && p.getPrice() > 100) {
                expected.add(p);
            }
        }

        // TODO: Stream API ile yaz
        List<Product> result = null;

        assertThat(result).containsExactlyInAnyOrderElementsOf(expected);
    }

    // Exercise 2 — "Baby" kategorisinde ürünü olan siparişleri listele
    @Test
    void exercise2_ordersWithBabyProducts() {

        // Geleneksel yol (referans)
        List<Order> expected = new ArrayList<>();
        for (Order o : orderRepo.findAll()) {
            boolean hasBaby = false;
            for (Product p : o.getProducts()) {
                if ("Baby".equals(p.getCategory())) {
                    hasBaby = true;
                    break;
                }
            }
            if (hasBaby) {
                expected.add(o);
            }
        }

        // TODO: Stream API ile yaz
        List<Order> result = null;

        assertThat(result).containsExactlyInAnyOrderElementsOf(expected);
    }

    // Exercise 3 — "Toys" kategorisindeki ürünlere %10 indirim uygula (orijinal fiyatı değiştirme, yeni Product nesneleri döndür)
    @Test
    void exercise3_toysWithTenPercentDiscount() {

        // Geleneksel yol (referans)
        List<Product> expected = new ArrayList<>();
        for (Product p : productRepo.findAll()) {
            if ("Toys".equals(p.getCategory())) {
                Product discounted = new Product(p.getId(), p.getName(), p.getCategory(), p.getPrice() * 0.9);
                expected.add(discounted);
            }
        }

        // TODO: Stream API ile yaz
        List<Product> result = null;

        assertThat(result).isNotNull();
        assertThat(result).hasSameSizeAs(expected);
        for (Product p : result) {
            assertThat(p.getCategory()).isEqualTo("Toys");
        }
        double expectedTotal = expected.stream().mapToDouble(Product::getPrice).sum();
        double resultTotal   = result.stream().mapToDouble(Product::getPrice).sum();
        assertThat(resultTotal).isCloseTo(expectedTotal, within(0.01));
    }

    // Exercise 4 — Tier-2 müşterilerin 01-Feb-2021 ile 01-Apr-2021 arasındaki siparişlerindeki ürünleri (tekrarsız) listele
    @Test
    void exercise4_tier2CustomerProductsBetweenFebAndApr2021() {

        LocalDate start = LocalDate.of(2021, 2, 1);
        LocalDate end   = LocalDate.of(2021, 4, 1);

        // Geleneksel yol (referans)
        Set<Product> seen = new HashSet<>();
        List<Product> expected = new ArrayList<>();
        for (Order o : orderRepo.findAll()) {
            if (o.getCustomer().getTier() == 2
                    && !o.getOrderDate().isBefore(start)
                    && !o.getOrderDate().isAfter(end)) {
                for (Product p : o.getProducts()) {
                    if (seen.add(p)) {
                        expected.add(p);
                    }
                }
            }
        }

        // TODO: Stream API ile yaz (flatMap + distinct)
        List<Product> result = null;

        assertThat(result).containsExactlyInAnyOrderElementsOf(expected);
    }

    // Exercise 5 — "Books" kategorisindeki en ucuz ürünü bul
    @Test
    void exercise5_cheapestBookProduct() {

        // Geleneksel yol (referans)
        Product expected = null;
        for (Product p : productRepo.findAll()) {
            if ("Books".equals(p.getCategory())) {
                if (expected == null || p.getPrice() < expected.getPrice()) {
                    expected = p;
                }
            }
        }

        // TODO: Stream API ile yaz (min)
        Optional<Product> result = Optional.empty();

        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(expected);
    }

    // Exercise 6 — En son verilen 3 siparişi getir
    @Test
    void exercise6_threeLatestOrders() {

        // Geleneksel yol (referans)
        List<Order> allOrders = new ArrayList<>(orderRepo.findAll());
        allOrders.sort((a, b) -> b.getOrderDate().compareTo(a.getOrderDate()));
        List<Order> expected = allOrders.subList(0, Math.min(3, allOrders.size()));

        // TODO: Stream API ile yaz (sorted + limit)
        List<Order> result = null;

        assertThat(result).containsExactlyInAnyOrderElementsOf(expected);
    }

    // Exercise 7 — 15-Mar-2021 siparişlerini konsola logla, ürün listesini döndür
    @Test
    void exercise7_march15OrdersLogAndProducts() {

        LocalDate targetDate = LocalDate.of(2021, 3, 15);

        // Geleneksel yol (referans)
        List<Product> expected = new ArrayList<>();
        for (Order o : orderRepo.findAll()) {
            if (targetDate.equals(o.getOrderDate())) {
                System.out.println("[Geleneksel] Sipariş: " + o.getId());
                expected.addAll(o.getProducts());
            }
        }

        // TODO: Stream API ile yaz (peek + flatMap)
        //       peek ile sipariş id'lerini System.out.println ile logla
        List<Product> result = null;

        assertThat(result).containsExactlyInAnyOrderElementsOf(expected);
    }

    // Exercise 8 — Şubat 2021'deki tüm siparişlerin toplam tutarını hesapla
    @Test
    void exercise8_totalSumOfOrdersInFeb2021() {

        LocalDate febStart = LocalDate.of(2021, 2, 1);
        LocalDate febEnd   = LocalDate.of(2021, 2, 28);

        // Geleneksel yol (referans)
        double expected = 0;
        for (Order o : orderRepo.findAll()) {
            if (!o.getOrderDate().isBefore(febStart) && !o.getOrderDate().isAfter(febEnd)) {
                for (Product p : o.getProducts()) {
                    expected += p.getPrice();
                }
            }
        }

        // TODO: Stream API ile yaz (mapToDouble + sum)
        double result = 0;

        assertThat(result).isCloseTo(expected, within(0.01));
    }

    // Exercise 9 — 14-Mar-2021 siparişlerinin ortalama tutarını hesapla
    @Test
    void exercise9_averageOrderPaymentOnMarch14() {

        LocalDate targetDate = LocalDate.of(2021, 3, 14);

        // Geleneksel yol (referans)
        double total = 0;
        int count = 0;
        for (Order o : orderRepo.findAll()) {
            if (targetDate.equals(o.getOrderDate())) {
                for (Product p : o.getProducts()) {
                    total += p.getPrice();
                }
                count++;
            }
        }
        double expected = count > 0 ? total / count : 0;

        // TODO: Stream API ile yaz (mapToDouble + average)
        OptionalDouble result = OptionalDouble.empty();

        assertThat(result).isPresent();
        assertThat(result.getAsDouble()).isCloseTo(expected, within(0.01));
    }

    // Exercise 10 — "Books" kategorisindeki ürünlerin istatistiklerini getir (count, sum, min, max, average)
    @Test
    void exercise10_booksCategoryStatistics() {

        // Geleneksel yol (referans)
        long   expectedCount = 0;
        double expectedSum   = 0, expectedMin = Double.MAX_VALUE, expectedMax = Double.MIN_VALUE;
        for (Product p : productRepo.findAll()) {
            if ("Books".equals(p.getCategory())) {
                expectedCount++;
                expectedSum += p.getPrice();
                if (p.getPrice() < expectedMin) expectedMin = p.getPrice();
                if (p.getPrice() > expectedMax) expectedMax = p.getPrice();
            }
        }
        double expectedAvg = expectedCount > 0 ? expectedSum / expectedCount : 0;

        // TODO: Stream API ile yaz (summaryStatistics)
        DoubleSummaryStatistics result = null;

        assertThat(result).isNotNull();
        assertThat(result.getCount()).isEqualTo(expectedCount);
        assertThat(result.getSum()).isCloseTo(expectedSum, within(0.01));
        assertThat(result.getMin()).isCloseTo(expectedMin, within(0.01));
        assertThat(result.getMax()).isCloseTo(expectedMax, within(0.01));
        assertThat(result.getAverage()).isCloseTo(expectedAvg, within(0.01));
    }

    // Exercise 11 — Sipariş id → siparişteki ürün sayısı map'i oluştur
    @Test
    void exercise11_orderIdToProductCount() {

        // Geleneksel yol (referans)
        Map<Long, Integer> expected = new HashMap<>();
        for (Order o : orderRepo.findAll()) {
            expected.put(o.getId(), o.getProducts().size());
        }

        // TODO: Stream API ile yaz (Collectors.toMap)
        Map<Long, Integer> result = null;

        assertThat(result).containsAllEntriesOf(expected);
    }

    // Exercise 12 — Müşteriye göre siparişleri grupla
    @Test
    void exercise12_ordersGroupedByCustomer() {

        // Geleneksel yol (referans)
        Map<Customer, List<Order>> expected = new HashMap<>();
        for (Order o : orderRepo.findAll()) {
            expected.computeIfAbsent(o.getCustomer(), k -> new ArrayList<>()).add(o);
        }

        // TODO: Stream API ile yaz (Collectors.groupingBy)
        Map<Customer, List<Order>> result = null;

        assertThat(result).isNotNull();
        assertThat(result.keySet()).containsExactlyInAnyOrderElementsOf(expected.keySet());
        for (Customer c : expected.keySet()) {
            assertThat(result.get(c)).containsExactlyInAnyOrderElementsOf(expected.get(c));
        }
    }

    // Exercise 13 — Her sipariş için toplam ürün tutarını hesapla (Map<Order, Double>)
    @Test
    void exercise13_orderToTotalProductSum() {

        // Geleneksel yol (referans)
        Map<Order, Double> expected = new HashMap<>();
        for (Order o : orderRepo.findAll()) {
            double total = 0;
            for (Product p : o.getProducts()) {
                total += p.getPrice();
            }
            expected.put(o, total);
        }

        // TODO: Stream API ile yaz (Collectors.toMap + iç stream)
        Map<Order, Double> result = null;

        assertThat(result).isNotNull();
        for (Order o : expected.keySet()) {
            assertThat(result.get(o)).isCloseTo(expected.get(o), within(0.01));
        }
    }

    // Exercise 14 — Kategoriye göre ürün adları listesi oluştur (Map<String, List<String>>)
    @Test
    void exercise14_productNamesByCategory() {

        // Geleneksel yol (referans)
        Map<String, List<String>> expected = new HashMap<>();
        for (Product p : productRepo.findAll()) {
            expected.computeIfAbsent(p.getCategory(), k -> new ArrayList<>()).add(p.getName());
        }

        // TODO: Stream API ile yaz (Collectors.groupingBy + Collectors.mapping)
        Map<String, List<String>> result = null;

        assertThat(result).isNotNull();
        assertThat(result.keySet()).containsExactlyInAnyOrderElementsOf(expected.keySet());
        for (String category : expected.keySet()) {
            assertThat(result.get(category))
                    .containsExactlyInAnyOrderElementsOf(expected.get(category));
        }
    }

    // Exercise 15 — Kategoriye göre en pahalı ürünü bul (Map<String, Optional<Product>>)
    @Test
    void exercise15_mostExpensiveProductByCategory() {

        // Geleneksel yol (referans)
        Map<String, Product> expected = new HashMap<>();
        for (Product p : productRepo.findAll()) {
            expected.merge(p.getCategory(), p,
                    (existing, candidate) -> candidate.getPrice() > existing.getPrice() ? candidate : existing);
        }

        // TODO: Stream API ile yaz (Collectors.groupingBy + Collectors.maxBy)
        Map<String, Optional<Product>> result = null;

        assertThat(result).isNotNull();
        assertThat(result.keySet()).containsExactlyInAnyOrderElementsOf(expected.keySet());
        for (String category : expected.keySet()) {
            assertThat(result.get(category)).isPresent();
            assertThat(result.get(category).get()).isEqualTo(expected.get(category));
        }
    }
}

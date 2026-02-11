package com.example.ecommerce.controller;

import com.example.ecommerce.model.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final List<Product> products = new ArrayList<>();
    private final AtomicLong idSeq = new AtomicLong(1);

    public ProductController() {
        products.add(new Product(idSeq.getAndIncrement(), "Laptop Pro 15", "15-inch laptop", 1499.99, "Electronics", 10, "TechBrand"));
        products.add(new Product(idSeq.getAndIncrement(), "Wireless Mouse", "Ergonomic mouse", 29.99, "Electronics", 0, "TechBrand"));
        products.add(new Product(idSeq.getAndIncrement(), "Running Shoes", "Comfortable sports shoes", 89.99, "Footwear", 25, "Sporty"));
        products.add(new Product(idSeq.getAndIncrement(), "Coffee Maker", "Automatic drip coffee maker", 59.99, "Home Appliances", 15, "HomePro"));
        products.add(new Product(idSeq.getAndIncrement(), "Smartphone X", "Latest smartphone model", 999.0, "Electronics", 5, "PhoneCorp"));
        products.add(new Product(idSeq.getAndIncrement(), "Office Chair", "Ergonomic chair", 199.99, "Furniture", 12, "ComfortCo"));
        products.add(new Product(idSeq.getAndIncrement(), "Water Bottle", "Insulated bottle", 24.5, "Accessories", 100, "Hydro"));
        products.add(new Product(idSeq.getAndIncrement(), "Bluetooth Speaker", "Portable speaker", 49.99, "Electronics", 30, "SoundWave"));
        products.add(new Product(idSeq.getAndIncrement(), "Electric Kettle", "1.7L capacity", 39.99, "Home Appliances", 20, "HomePro"));
        products.add(new Product(idSeq.getAndIncrement(), "Backpack", "Travel backpack", 79.99, "Accessories", 40, "TravelLite"));
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAll(@RequestParam(name = "page", required = false) Integer page,
                                                @RequestParam(name = "limit", required = false) Integer limit) {
        List<Product> list = products.stream().sorted(Comparator.comparing(Product::getProductId)).collect(Collectors.toList());
        if (page == null || limit == null) {
            return ResponseEntity.ok(list);
        }
        int p = Math.max(page, 1);
        int l = Math.max(limit, 1);
        int from = (p - 1) * l;
        int to = Math.min(from + l, list.size());
        if (from >= list.size()) {
            return ResponseEntity.ok(new ArrayList<>());
        }
        return ResponseEntity.ok(list.subList(from, to));
    }

    @GetMapping("/{productId}")
    public ResponseEntity<Product> getById(@PathVariable Long productId) {
        Optional<Product> result = products.stream().filter(p -> p.getProductId().equals(productId)).findFirst();
        return result.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> getByCategory(@PathVariable String category) {
        String c = category.toLowerCase();
        List<Product> filtered = products.stream()
                .filter(p -> p.getCategory() != null && p.getCategory().toLowerCase().equals(c))
                .collect(Collectors.toList());
        return ResponseEntity.ok(filtered);
    }

    @GetMapping("/brand/{brand}")
    public ResponseEntity<List<Product>> getByBrand(@PathVariable String brand) {
        String b = brand.toLowerCase();
        List<Product> filtered = products.stream()
                .filter(p -> p.getBrand() != null && p.getBrand().toLowerCase().equals(b))
                .collect(Collectors.toList());
        return ResponseEntity.ok(filtered);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Product>> search(@RequestParam String keyword) {
        String k = keyword.toLowerCase();
        List<Product> filtered = products.stream()
                .filter(p -> (p.getName() != null && p.getName().toLowerCase().contains(k)) ||
                             (p.getDescription() != null && p.getDescription().toLowerCase().contains(k)))
                .collect(Collectors.toList());
        return ResponseEntity.ok(filtered);
    }

    @GetMapping("/price-range")
    public ResponseEntity<List<Product>> byPriceRange(@RequestParam Double min, @RequestParam Double max) {
        List<Product> filtered = products.stream()
                .filter(p -> p.getPrice() != null && p.getPrice() >= min && p.getPrice() <= max)
                .collect(Collectors.toList());
        return ResponseEntity.ok(filtered);
    }

    @GetMapping("/in-stock")
    public ResponseEntity<List<Product>> inStock() {
        List<Product> filtered = products.stream()
                .filter(p -> p.getStockQuantity() > 0)
                .collect(Collectors.toList());
        return ResponseEntity.ok(filtered);
    }

    @PostMapping
    public ResponseEntity<Product> create(@RequestBody Product product) {
        product.setProductId(idSeq.getAndIncrement());
        products.add(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }

    @PutMapping("/{productId}")
    public ResponseEntity<Product> update(@PathVariable Long productId, @RequestBody Product updated) {
        Optional<Product> existing = products.stream().filter(p -> p.getProductId().equals(productId)).findFirst();
        if (existing.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        Product p = existing.get();
        p.setName(updated.getName());
        p.setDescription(updated.getDescription());
        p.setPrice(updated.getPrice());
        p.setCategory(updated.getCategory());
        p.setStockQuantity(updated.getStockQuantity());
        p.setBrand(updated.getBrand());
        return ResponseEntity.ok(p);
    }

    @PatchMapping("/{productId}/stock")
    public ResponseEntity<Product> updateStock(@PathVariable Long productId, @RequestParam("quantity") Integer quantity) {
        Optional<Product> existing = products.stream().filter(p -> p.getProductId().equals(productId)).findFirst();
        if (existing.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        Product p = existing.get();
        p.setStockQuantity(quantity == null ? p.getStockQuantity() : quantity);
        return ResponseEntity.ok(p);
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> delete(@PathVariable Long productId) {
        boolean removed = products.removeIf(p -> p.getProductId().equals(productId));
        if (removed) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}


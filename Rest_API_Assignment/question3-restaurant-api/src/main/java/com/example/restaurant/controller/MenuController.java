package com.example.restaurant.controller;

import com.example.restaurant.model.MenuItem;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/menu")
public class MenuController {
    private final List<MenuItem> items = new ArrayList<>();
    private final AtomicLong idSeq = new AtomicLong(1);

    public MenuController() {
        items.add(new MenuItem(idSeq.getAndIncrement(), "Bruschetta", "Grilled bread with tomato", 6.5, "Appetizer", true));
        items.add(new MenuItem(idSeq.getAndIncrement(), "Caesar Salad", "Romaine lettuce with dressing", 8.0, "Appetizer", true));
        items.add(new MenuItem(idSeq.getAndIncrement(), "Margherita Pizza", "Tomato, mozzarella, basil", 12.0, "Main Course", true));
        items.add(new MenuItem(idSeq.getAndIncrement(), "Grilled Salmon", "Salmon with lemon butter", 18.5, "Main Course", false));
        items.add(new MenuItem(idSeq.getAndIncrement(), "Cheeseburger", "Beef patty with cheese", 11.0, "Main Course", true));
        items.add(new MenuItem(idSeq.getAndIncrement(), "Chocolate Cake", "Rich chocolate slice", 7.0, "Dessert", true));
        items.add(new MenuItem(idSeq.getAndIncrement(), "Ice Cream", "Vanilla scoop", 5.0, "Dessert", true));
        items.add(new MenuItem(idSeq.getAndIncrement(), "Lemonade", "Fresh lemon drink", 3.5, "Beverage", true));
    }

    @GetMapping
    public ResponseEntity<List<MenuItem>> getAll() {
        return ResponseEntity.ok(items);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MenuItem> getById(@PathVariable Long id) {
        Optional<MenuItem> result = items.stream().filter(i -> i.getId().equals(id)).findFirst();
        return result.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<MenuItem>> getByCategory(@PathVariable String category) {
        String c = category.toLowerCase();
        List<MenuItem> filtered = items.stream()
                .filter(i -> i.getCategory() != null && i.getCategory().toLowerCase().equals(c))
                .collect(Collectors.toList());
        return ResponseEntity.ok(filtered);
    }

    @GetMapping("/available")
    public ResponseEntity<List<MenuItem>> getByAvailability(@RequestParam(defaultValue = "true") boolean available) {
        List<MenuItem> filtered = items.stream()
                .filter(i -> i.isAvailable() == available)
                .collect(Collectors.toList());
        return ResponseEntity.ok(filtered);
    }

    @GetMapping("/search")
    public ResponseEntity<List<MenuItem>> searchByName(@RequestParam String name) {
        String n = name.toLowerCase();
        List<MenuItem> filtered = items.stream()
                .filter(i -> i.getName() != null && i.getName().toLowerCase().contains(n))
                .collect(Collectors.toList());
        return ResponseEntity.ok(filtered);
    }

    @PostMapping
    public ResponseEntity<MenuItem> create(@RequestBody MenuItem item) {
        item.setId(idSeq.getAndIncrement());
        items.add(item);
        return ResponseEntity.status(HttpStatus.CREATED).body(item);
    }

    @PutMapping("/{id}/availability")
    public ResponseEntity<MenuItem> toggleAvailability(@PathVariable Long id) {
        Optional<MenuItem> existing = items.stream().filter(i -> i.getId().equals(id)).findFirst();
        if (existing.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        MenuItem i = existing.get();
        i.setAvailable(!i.isAvailable());
        return ResponseEntity.ok(i);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean removed = items.removeIf(i -> i.getId().equals(id));
        if (removed) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}


package com.example.library.controller;

import com.example.library.model.Book;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final List<Book> books = new ArrayList<>();
    private final AtomicLong idSeq = new AtomicLong(1);

    public BookController() {
        books.add(new Book(idSeq.getAndIncrement(), "Clean Code", "Robert Martin", "978-0132350884", 2008));
        books.add(new Book(idSeq.getAndIncrement(), "Effective Java", "Joshua Bloch", "978-0134685991", 2018));
        books.add(new Book(idSeq.getAndIncrement(), "The Pragmatic Programmer", "Andrew Hunt", "978-0135957059", 1999));
    }

    @GetMapping
    public ResponseEntity<List<Book>> getAll() {
        return ResponseEntity.ok(books);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getById(@PathVariable Long id) {
        Optional<Book> result = books.stream().filter(b -> b.getId().equals(id)).findFirst();
        return result.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @GetMapping("/search")
    public ResponseEntity<List<Book>> searchByTitle(@RequestParam String title) {
        String t = title.toLowerCase();
        List<Book> filtered = books.stream()
                .filter(b -> b.getTitle() != null && b.getTitle().toLowerCase().contains(t))
                .collect(Collectors.toList());
        return ResponseEntity.ok(filtered);
    }

    @PostMapping
    public ResponseEntity<Book> add(@RequestBody Book book) {
        book.setId(idSeq.getAndIncrement());
        books.add(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(book);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean removed = books.removeIf(b -> b.getId().equals(id));
        if (removed) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}


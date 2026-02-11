package com.example.student.controller;

import com.example.student.model.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final List<Student> students = new ArrayList<>();
    private final AtomicLong idSeq = new AtomicLong(1);

    public StudentController() {
        students.add(new Student(idSeq.getAndIncrement(), "Alice", "Smith", "alice@example.com", "Computer Science", 3.9));
        students.add(new Student(idSeq.getAndIncrement(), "Bob", "Johnson", "bob@example.com", "Mathematics", 3.4));
        students.add(new Student(idSeq.getAndIncrement(), "Carol", "Williams", "carol@example.com", "Physics", 3.7));
        students.add(new Student(idSeq.getAndIncrement(), "David", "Brown", "david@example.com", "Computer Science", 3.2));
        students.add(new Student(idSeq.getAndIncrement(), "Eve", "Davis", "eve@example.com", "Chemistry", 3.8));
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAll() {
        return ResponseEntity.ok(students);
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<Student> getById(@PathVariable Long studentId) {
        Optional<Student> result = students.stream().filter(s -> s.getStudentId().equals(studentId)).findFirst();
        return result.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @GetMapping("/major/{major}")
    public ResponseEntity<List<Student>> getByMajor(@PathVariable String major) {
        String m = major.toLowerCase();
        List<Student> filtered = students.stream()
                .filter(s -> s.getMajor() != null && s.getMajor().toLowerCase().equals(m))
                .collect(Collectors.toList());
        return ResponseEntity.ok(filtered);
    }

    @GetMapping("/filter")
    public ResponseEntity<List<Student>> filterByGpa(@RequestParam("gpa") Double minGpa) {
        List<Student> filtered = students.stream()
                .filter(s -> s.getGpa() != null && s.getGpa() >= minGpa)
                .collect(Collectors.toList());
        return ResponseEntity.ok(filtered);
    }

    @PostMapping
    public ResponseEntity<Student> create(@RequestBody Student student) {
        student.setStudentId(idSeq.getAndIncrement());
        students.add(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    @PutMapping("/{studentId}")
    public ResponseEntity<Student> update(@PathVariable Long studentId, @RequestBody Student updated) {
        Optional<Student> existing = students.stream().filter(s -> s.getStudentId().equals(studentId)).findFirst();
        if (existing.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        Student s = existing.get();
        s.setFirstName(updated.getFirstName());
        s.setLastName(updated.getLastName());
        s.setEmail(updated.getEmail());
        s.setMajor(updated.getMajor());
        s.setGpa(updated.getGpa());
        return ResponseEntity.ok(s);
    }
}


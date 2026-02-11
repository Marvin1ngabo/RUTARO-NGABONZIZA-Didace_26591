package com.example.task.controller;

import com.example.task.model.Task;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final List<Task> tasks = new ArrayList<>();
    private final AtomicLong idSeq = new AtomicLong(1);

    public TaskController() {
        tasks.add(new Task(idSeq.getAndIncrement(), "Buy groceries", "Milk, eggs, bread", false, "MEDIUM", "2026-02-20"));
        tasks.add(new Task(idSeq.getAndIncrement(), "Finish report", "Quarterly analysis", false, "HIGH", "2026-02-15"));
        tasks.add(new Task(idSeq.getAndIncrement(), "Gym", "Leg day workout", true, "LOW", "2026-02-12"));
        tasks.add(new Task(idSeq.getAndIncrement(), "Doctor appointment", "Annual checkup", false, "HIGH", "2026-02-25"));
        tasks.add(new Task(idSeq.getAndIncrement(), "Call plumber", "Fix kitchen sink", false, "MEDIUM", "2026-02-18"));
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAll() {
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/{taskId}")
    public ResponseEntity<Task> getById(@PathVariable Long taskId) {
        Optional<Task> result = tasks.stream().filter(t -> t.getTaskId().equals(taskId)).findFirst();
        return result.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @GetMapping("/status")
    public ResponseEntity<List<Task>> getByStatus(@RequestParam("completed") boolean completed) {
        List<Task> filtered = tasks.stream().filter(t -> t.isCompleted() == completed).collect(Collectors.toList());
        return ResponseEntity.ok(filtered);
    }

    @GetMapping("/priority/{priority}")
    public ResponseEntity<List<Task>> getByPriority(@PathVariable String priority) {
        String p = priority.toUpperCase();
        List<Task> filtered = tasks.stream()
                .filter(t -> t.getPriority() != null && t.getPriority().toUpperCase().equals(p))
                .collect(Collectors.toList());
        return ResponseEntity.ok(filtered);
    }

    @PostMapping
    public ResponseEntity<Task> create(@RequestBody Task task) {
        task.setTaskId(idSeq.getAndIncrement());
        tasks.add(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(task);
    }

    @PutMapping("/{taskId}")
    public ResponseEntity<Task> update(@PathVariable Long taskId, @RequestBody Task updated) {
        Optional<Task> existing = tasks.stream().filter(t -> t.getTaskId().equals(taskId)).findFirst();
        if (existing.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        Task t = existing.get();
        t.setTitle(updated.getTitle());
        t.setDescription(updated.getDescription());
        t.setCompleted(updated.isCompleted());
        t.setPriority(updated.getPriority());
        t.setDueDate(updated.getDueDate());
        return ResponseEntity.ok(t);
    }

    @PatchMapping("/{taskId}/complete")
    public ResponseEntity<Task> markComplete(@PathVariable Long taskId) {
        Optional<Task> existing = tasks.stream().filter(t -> t.getTaskId().equals(taskId)).findFirst();
        if (existing.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        Task t = existing.get();
        t.setCompleted(true);
        return ResponseEntity.ok(t);
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> delete(@PathVariable Long taskId) {
        boolean removed = tasks.removeIf(t -> t.getTaskId().equals(taskId));
        if (removed) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}


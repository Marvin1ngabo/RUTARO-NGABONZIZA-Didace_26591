package com.example.userprofile.controller;

import com.example.userprofile.model.UserProfile;
import com.example.userprofile.response.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
public class UserProfileController {
    private final List<UserProfile> users = new ArrayList<>();
    private final AtomicLong idSeq = new AtomicLong(1);

    public UserProfileController() {
        users.add(new UserProfile(idSeq.getAndIncrement(), "john_doe", "john@example.com", "John Doe", 28, "USA", "Software engineer", true));
        users.add(new UserProfile(idSeq.getAndIncrement(), "jane_smith", "jane@example.com", "Jane Smith", 32, "UK", "Designer", false));
        users.add(new UserProfile(idSeq.getAndIncrement(), "ali_khan", "ali@example.com", "Ali Khan", 24, "Pakistan", "Student", true));
        users.add(new UserProfile(idSeq.getAndIncrement(), "maria_garcia", "maria@example.com", "Maria Garcia", 41, "Spain", "Chef", true));
        users.add(new UserProfile(idSeq.getAndIncrement(), "lee_wong", "lee@example.com", "Lee Wong", 29, "China", "Photographer", false));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserProfile>>> getAll() {
        return ResponseEntity.ok(new ApiResponse<>(true, "Fetched all user profiles", users));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserProfile>> getById(@PathVariable Long userId) {
        Optional<UserProfile> result = users.stream().filter(u -> u.getUserId().equals(userId)).findFirst();
        if (result.isPresent()) {
            return ResponseEntity.ok(new ApiResponse<>(true, "User profile found", result.get()));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>(false, "User profile not found", null));
    }

    @GetMapping("/search/username")
    public ResponseEntity<ApiResponse<List<UserProfile>>> searchByUsername(@RequestParam String username) {
        String u = username.toLowerCase();
        List<UserProfile> filtered = users.stream()
                .filter(x -> x.getUsername() != null && x.getUsername().toLowerCase().contains(u))
                .collect(Collectors.toList());
        return ResponseEntity.ok(new ApiResponse<>(true, "Search by username", filtered));
    }

    @GetMapping("/search/country/{country}")
    public ResponseEntity<ApiResponse<List<UserProfile>>> byCountry(@PathVariable String country) {
        String c = country.toLowerCase();
        List<UserProfile> filtered = users.stream()
                .filter(x -> x.getCountry() != null && x.getCountry().toLowerCase().equals(c))
                .collect(Collectors.toList());
        return ResponseEntity.ok(new ApiResponse<>(true, "Filtered by country", filtered));
    }

    @GetMapping("/search/age-range")
    public ResponseEntity<ApiResponse<List<UserProfile>>> byAgeRange(@RequestParam int min, @RequestParam int max) {
        List<UserProfile> filtered = users.stream()
                .filter(x -> x.getAge() >= min && x.getAge() <= max)
                .collect(Collectors.toList());
        return ResponseEntity.ok(new ApiResponse<>(true, "Filtered by age range", filtered));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserProfile>> create(@RequestBody UserProfile user) {
        user.setUserId(idSeq.getAndIncrement());
        users.add(user);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(true, "User profile created successfully", user));
    }

    @PutMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserProfile>> update(@PathVariable Long userId, @RequestBody UserProfile updated) {
        Optional<UserProfile> existing = users.stream().filter(u -> u.getUserId().equals(userId)).findFirst();
        if (existing.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "User profile not found", null));
        }
        UserProfile u = existing.get();
        u.setUsername(updated.getUsername());
        u.setEmail(updated.getEmail());
        u.setFullName(updated.getFullName());
        u.setAge(updated.getAge());
        u.setCountry(updated.getCountry());
        u.setBio(updated.getBio());
        u.setActive(updated.isActive());
        return ResponseEntity.ok(new ApiResponse<>(true, "User profile updated", u));
    }

    @PatchMapping("/{userId}/activate")
    public ResponseEntity<ApiResponse<UserProfile>> activate(@PathVariable Long userId) {
        Optional<UserProfile> existing = users.stream().filter(u -> u.getUserId().equals(userId)).findFirst();
        if (existing.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "User profile not found", null));
        }
        UserProfile u = existing.get();
        u.setActive(true);
        return ResponseEntity.ok(new ApiResponse<>(true, "User profile activated", u));
    }

    @PatchMapping("/{userId}/deactivate")
    public ResponseEntity<ApiResponse<UserProfile>> deactivate(@PathVariable Long userId) {
        Optional<UserProfile> existing = users.stream().filter(u -> u.getUserId().equals(userId)).findFirst();
        if (existing.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "User profile not found", null));
        }
        UserProfile u = existing.get();
        u.setActive(false);
        return ResponseEntity.ok(new ApiResponse<>(true, "User profile deactivated", u));
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long userId) {
        boolean removed = users.removeIf(u -> u.getUserId().equals(userId));
        if (!removed) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "User profile not found", null));
        }
        return ResponseEntity.ok(new ApiResponse<>(true, "User profile deleted", null));
    }
}


package com.devconnect.DevConnectB.controllers;

import com.devconnect.DevConnectB.model.Developer;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/v1/developers")
public class DeveloperController {

    // In-memory storage: data is lost when the app restarts.
    // ConcurrentHashMap is thread-safe, so it is safe when many requests come at once.
    private final Map<Long, Developer> developerStore = new ConcurrentHashMap<>();

    // Generates unique ids: 1, 2, 3, ... (AtomicLong is thread-safe)
    private final AtomicLong idCounter = new AtomicLong(1);

    // GET /api/v1/developers -> list of all developers
    @GetMapping
    public List<Developer> getAllDevelopers() {
        return new ArrayList<>(developerStore.values());
    }

    // GET /api/v1/developers/{id} -> one developer, or 404 if not found
    @GetMapping("/{id}")
    public ResponseEntity<Developer> getDeveloperById(@PathVariable Long id) {
        Developer developer = developerStore.get(id);
        if (developer == null) {
            return ResponseEntity.notFound().build(); // 404
        }
        return ResponseEntity.ok(developer); // 200
    }

    // POST /api/v1/developers -> create a developer from the JSON body
    @PostMapping
    public ResponseEntity<Developer> createDeveloper(@RequestBody Developer developer) {
        // Email must be unique: return 409 Conflict if it is already used
        for (Developer existing : developerStore.values()) {
            if (existing.getEmail() != null && existing.getEmail().equalsIgnoreCase(developer.getEmail())) {
                return ResponseEntity.status(HttpStatus.CONFLICT).build(); // 409
            }
        }

        developer.setId(idCounter.getAndIncrement());
        developerStore.put(developer.getId(), developer);
        return ResponseEntity.status(HttpStatus.CREATED).body(developer); // 201
    }

    // GET /api/v1/developers/search?skill=Java -> developers who have that skill
    @GetMapping("/search")
    public List<Developer> searchBySkill(@RequestParam String skill) {
        List<Developer> result = new ArrayList<>();
        for (Developer developer : developerStore.values()) {
            for (String s : developer.getSkills()) {
                if (s.equalsIgnoreCase(skill)) {
                    result.add(developer);
                    break;
                }
            }
        }
        return result;
    }

    // PUT /api/v1/developers/{id} -> replace the whole developer, or 404 if not found
    @PutMapping("/{id}")
    public ResponseEntity<Developer> replaceDeveloper(@PathVariable Long id, @RequestBody Developer developer) {
        if (!developerStore.containsKey(id)) {
            return ResponseEntity.notFound().build(); // 404
        }
        developer.setId(id); // keep the same id
        developerStore.put(id, developer);
        return ResponseEntity.ok(developer); // 200
    }
}

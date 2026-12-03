package com.devconnect.DevConnectB.controllers;

import com.devconnect.DevConnectB.model.Developer;
import com.devconnect.DevConnectB.service.DeveloperService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// The controller only handles HTTP (URLs, status codes).
// All the logic now lives in the service layer.
@RestController
@RequestMapping("/api/v1/developers")
public class DeveloperController {

    private final DeveloperService developerService;

    // Constructor injection: Spring creates DeveloperServiceImpl and passes it in here
    public DeveloperController(DeveloperService developerService) {
        this.developerService = developerService;
    }

    // GET /api/v1/developers -> list of all developers
    @GetMapping
    public List<Developer> getAllDevelopers() {
        return developerService.getAllDevelopers();
    }

    // GET /api/v1/developers/{id} -> one developer, or 404 if not found
    @GetMapping("/{id}")
    public ResponseEntity<Developer> getDeveloperById(@PathVariable Long id) {
        Developer developer = developerService.getDeveloperById(id);
        if (developer == null) {
            return ResponseEntity.notFound().build(); // 404
        }
        return ResponseEntity.ok(developer); // 200
    }

    // GET /api/v1/developers/search?skill=Java -> developers who have that skill
    @GetMapping("/search")
    public List<Developer> searchBySkill(@RequestParam String skill) {
        return developerService.searchBySkill(skill);
    }

    // POST /api/v1/developers -> create a developer, or 409 if the email is already used
    @PostMapping
    public ResponseEntity<Developer> createDeveloper(@RequestBody Developer developer) {
        Developer created = developerService.createDeveloper(developer);
        if (created == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build(); // 409
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(created); // 201
    }

    // PUT /api/v1/developers/{id} -> replace the whole developer, or 404 if not found
    @PutMapping("/{id}")
    public ResponseEntity<Developer> replaceDeveloper(@PathVariable Long id, @RequestBody Developer developer) {
        Developer updated = developerService.replaceDeveloper(id, developer);
        if (updated == null) {
            return ResponseEntity.notFound().build(); // 404
        }
        return ResponseEntity.ok(updated); // 200
    }
}

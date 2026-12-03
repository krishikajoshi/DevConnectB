package com.devconnect.DevConnectB.controllers;

import com.devconnect.DevConnectB.model.Developer;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/v1/developers")
public class DeveloperController {

    // In-memory storage: data is lost when the app restarts.
    // ConcurrentHashMap is thread-safe, so it is safe when many requests come at once.
    private final Map<Long, Developer> developerStore = new ConcurrentHashMap<>();

    // GET /api/v1/developers -> list of all developers
    @GetMapping
    public List<Developer> getAllDevelopers() {
        return new ArrayList<>(developerStore.values());
    }
}

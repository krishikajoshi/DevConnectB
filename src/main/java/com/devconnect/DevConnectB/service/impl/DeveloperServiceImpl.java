package com.devconnect.DevConnectB.service.impl;

import com.devconnect.DevConnectB.model.Developer;
import com.devconnect.DevConnectB.service.DeveloperService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

// The "how": the actual business logic. @Service lets Spring create it and inject it.
@Service
public class DeveloperServiceImpl implements DeveloperService {

    // In-memory storage: data is lost when the app restarts.
    // ConcurrentHashMap is thread-safe, so it is safe when many requests come at once.
    private final Map<Long, Developer> developerStore = new ConcurrentHashMap<>();

    // Generates unique ids: 1, 2, 3, ... (AtomicLong is thread-safe)
    private final AtomicLong idCounter = new AtomicLong(1);

    @Override
    public List<Developer> getAllDevelopers() {
        return new ArrayList<>(developerStore.values());
    }

    @Override
    public Developer getDeveloperById(Long id) {
        return developerStore.get(id);
    }

    @Override
    public List<Developer> searchBySkill(String skill) {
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

    @Override
    public Developer createDeveloper(Developer developer) {
        // Email must be unique
        for (Developer existing : developerStore.values()) {
            if (existing.getEmail() != null && existing.getEmail().equalsIgnoreCase(developer.getEmail())) {
                return null;
            }
        }

        developer.setId(idCounter.getAndIncrement());
        developerStore.put(developer.getId(), developer);
        return developer;
    }

    @Override
    public Developer replaceDeveloper(Long id, Developer developer) {
        if (!developerStore.containsKey(id)) {
            return null;
        }
        developer.setId(id); // keep the same id
        developerStore.put(id, developer);
        return developer;
    }
}

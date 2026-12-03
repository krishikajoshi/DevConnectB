package com.devconnect.DevConnectB.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Developer {

    private Long id;
    private String name;
    private String email;
    private String phoneNumber;
    private String bio;
    private String city;
    private List<String> skills = new ArrayList<>(); // never null
    private String linkedInURL;
    private String githubURL;
    private Double yearsOfExperience;
    private LocalDateTime createdAt;

    // Jackson needs an empty constructor to turn JSON into a Developer
    public Developer() {
        this.createdAt = LocalDateTime.now();
    }

    public Developer(Long id, String name, String email) {
        this();
        this.id = id;
        this.name = name;
        this.email = email;
    }

    // Replaces the skills list (copy so outside changes don't affect us)
    public void setSkills(List<String> skills) {
        this.skills = (skills == null) ? new ArrayList<>() : new ArrayList<>(skills);
    }

    public void addSkill(String skill) {
        this.skills.add(skill);
    }
}

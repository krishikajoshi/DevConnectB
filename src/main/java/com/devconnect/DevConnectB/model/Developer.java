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

    // ─── Getters and Setters ─────────────────────────────

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public List<String> getSkills() {
        return skills;
    }

    public String getLinkedInURL() {
        return linkedInURL;
    }

    public void setLinkedInURL(String linkedInURL) {
        this.linkedInURL = linkedInURL;
    }

    public String getGithubURL() {
        return githubURL;
    }

    public void setGithubURL(String githubURL) {
        this.githubURL = githubURL;
    }

    public Double getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(Double yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    // No setCreatedAt: creation time should never be changed
}
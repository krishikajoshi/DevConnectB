package com.devconnect.DevConnectB.service;

import com.devconnect.DevConnectB.model.Developer;

import java.util.List;

// The "what": which operations exist. The controller only knows this interface.
public interface DeveloperService {

    List<Developer> getAllDevelopers();

    // Returns null if no developer has this id
    Developer getDeveloperById(Long id);

    List<Developer> searchBySkill(String skill);

    // Returns null if the email is already used
    Developer createDeveloper(Developer developer);

    // Returns null if no developer has this id
    Developer replaceDeveloper(Long id, Developer developer);
}

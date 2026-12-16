package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponse;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;

    public DeveloperServiceImpl(DeveloperRepository developerRepository) {
        this.developerRepository = developerRepository;
    }

    @Override
    public List<Developer> getAllDevelopers() {
        return developerRepository.findAll();
    }

    @Override
    public Optional<Developer> getDeveloperById(Long developerId) {
        return developerRepository.findById(developerId);
    }

    @Override
    public List<Developer> getDevelopersBySkill(String skill) {

        return developerRepository.getDeveloperBySkill(skill);

    }

    @Override
    public DeveloperResponse createDeveloper(
            CreateDeveloperRequestDTO createDeveloperRequestDTO
    ) {

        if(developerRepository.existsByEmailOrPhoneNumber(createDeveloperRequestDTO.getEmail(),createDeveloperRequestDTO.getPhoneNumber())) {
            return null;
        }

        Developer newDeveloper = new Developer();
        newDeveloper.setName(createDeveloperRequestDTO.getName());
        newDeveloper.setEmail(createDeveloperRequestDTO.getEmail());
        newDeveloper.setPhoneNumber(createDeveloperRequestDTO.getPhoneNumber());
        newDeveloper.setBio(createDeveloperRequestDTO.getBio());
        newDeveloper.setGitHubURL(createDeveloperRequestDTO.getGithubUrl());
        newDeveloper.setLinkedInURL(createDeveloperRequestDTO.getLinkedInUrl());

        Developer saved= developerRepository.save(newDeveloper);

        

    }

}

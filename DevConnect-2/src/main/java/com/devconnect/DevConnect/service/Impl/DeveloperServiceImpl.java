package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponse;
import com.devconnect.DevConnect.dto.developer.PatchDeveloperRequestDTO;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Skill;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.SkillRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;
    private final SkillRepository skillRepository;

    public DeveloperServiceImpl(DeveloperRepository developerRepository,
                                SkillRepository skillRepository) {
        this.developerRepository = developerRepository;
        this.skillRepository = skillRepository;
    }

    @Override
    public List<DeveloperResponse> getAllDevelopers() {
        return toResponseList(developerRepository.findAll());
    }

    @Override
    public Optional<DeveloperResponse> getDeveloperById(Long developerId) {
        Optional<Developer> developer = developerRepository.findById(developerId);

        if(developer.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(toResponse(developer.get()));
    }

    @Override
    public List<DeveloperResponse> getDevelopersBySkill(String skill) {
        return toResponseList(developerRepository.getDeveloperBySkill(skill));
    }

    @Override
    public DeveloperResponse createDeveloper(CreateDeveloperRequestDTO request) {
        if(developerRepository.existsByEmailOrPhoneNumber(request.getEmail(), request.getPhoneNumber())) {
            return null;
        }

        Developer developer = new Developer();
        copyFields(developer, request);

        return toResponse(developerRepository.save(developer));
    }

    @Override
    public DeveloperResponse replaceDeveloper(Long id, CreateDeveloperRequestDTO request) {
        Developer developer = developerRepository.findById(id).orElse(null);

        if(developer == null || isDuplicate(id, request.getEmail(), request.getPhoneNumber())) {
            return null;
        }

        copyFields(developer, request);
        developer.setUpdatedAt(LocalDateTime.now());

        return toResponse(developerRepository.save(developer));
    }

    @Override
    public DeveloperResponse updateDeveloper(Long id, PatchDeveloperRequestDTO request) {
        Developer developer = developerRepository.findById(id).orElse(null);

        if(developer == null || isDuplicate(id, request.getEmail(), request.getPhoneNumber())) {
            return null;
        }

        if(request.getName() != null) developer.setName(request.getName());
        if(request.getEmail() != null) developer.setEmail(request.getEmail());
        if(request.getPhoneNumber() != null) developer.setPhoneNumber(request.getPhoneNumber());
        if(request.getBio() != null) developer.setBio(request.getBio());
        if(request.getGithubUrl() != null) developer.setGitHubURL(request.getGithubUrl());
        if(request.getLinkedInUrl() != null) developer.setLinkedInURL(request.getLinkedInUrl());
        if(request.getSkillIds() != null) setSkills(developer, request.getSkillIds());
        developer.setUpdatedAt(LocalDateTime.now());

        return toResponse(developerRepository.save(developer));
    }

    private boolean isDuplicate(Long id, String email, String phoneNumber) {
        if(email != null && developerRepository.existsByEmailAndDeveloperIdNot(email, id)) {
            return true;
        }

        return phoneNumber != null
                && developerRepository.existsByPhoneNumberAndDeveloperIdNot(phoneNumber, id);
    }

    private void copyFields(Developer developer, CreateDeveloperRequestDTO request) {
        developer.setName(request.getName());
        developer.setEmail(request.getEmail());
        developer.setPhoneNumber(request.getPhoneNumber());
        developer.setBio(request.getBio());
        developer.setGitHubURL(request.getGithubUrl());
        developer.setLinkedInURL(request.getLinkedInUrl());
        setSkills(developer, request.getSkillIds());
    }

    private void setSkills(Developer developer, List<Long> skillIds) {
        if(developer.getSkills() != null) {
            developer.getSkills().clear();
        }

        if(skillIds != null) {
            developer.addSkills(skillRepository.findAllById(skillIds));
        }
    }

    private List<DeveloperResponse> toResponseList(List<Developer> developers) {
        List<DeveloperResponse> responses = new ArrayList<>();

        for(Developer developer : developers) {
            responses.add(toResponse(developer));
        }

        return responses;
    }

    private DeveloperResponse toResponse(Developer developer) {
        DeveloperResponse response = new DeveloperResponse();
        response.setDeveloperId(developer.getDeveloperId());
        response.setName(developer.getName());
        response.setEmail(developer.getEmail());
        response.setPhoneNumber(developer.getPhoneNumber());
        response.setBio(developer.getBio());
        response.setGithubUrl(developer.getGitHubURL());
        response.setLinkedInUrl(developer.getLinkedInURL());
        response.setCreatedAt(developer.getCreatedAt());
        response.setUpdatedAt(developer.getUpdatedAt());

        List<String> skills = new ArrayList<>();
        if(developer.getSkills() != null) {
            for(Skill skill : developer.getSkills()) {
                skills.add(skill.getName());
            }
        }
        response.setSkills(skills);

        return response;
    }
}
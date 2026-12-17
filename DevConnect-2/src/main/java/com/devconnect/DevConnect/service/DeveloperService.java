package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponse;
import com.devconnect.DevConnect.dto.developer.PatchDeveloperRequestDTO;
import java.util.List;
import java.util.Optional;

public interface DeveloperService {

    public List<DeveloperResponse> getAllDevelopers();

    public Optional<DeveloperResponse> getDeveloperById(Long developerId);

    public List<DeveloperResponse> getDevelopersBySkill(String skill);

    public DeveloperResponse createDeveloper(CreateDeveloperRequestDTO request);

    public DeveloperResponse replaceDeveloper(Long id, CreateDeveloperRequestDTO request);

    public DeveloperResponse updateDeveloper(Long id, PatchDeveloperRequestDTO request);
}
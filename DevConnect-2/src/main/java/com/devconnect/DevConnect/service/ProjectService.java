package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.dto.project.CreateProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.PatchProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.ProjectResponse;
import java.util.List;

public interface ProjectService {

    public List<ProjectResponse> getAllProjects();

    public ProjectResponse getProjectById(Long id);

    public List<ProjectResponse> getProjectsBySkill(String skill);

    public List<ProjectResponse> getProjectsByDeveloperId(Long id);

    public ProjectResponse createProject(CreateProjectRequestDTO request);

    public ProjectResponse replaceProject(Long id, CreateProjectRequestDTO request);

    public ProjectResponse updateProject(Long id, PatchProjectRequestDTO request);
}
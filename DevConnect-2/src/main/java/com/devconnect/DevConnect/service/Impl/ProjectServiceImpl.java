package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.project.CreateProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.PatchProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.ProjectResponse;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.model.Skill;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.ProjectRepository;
import com.devconnect.DevConnect.repository.SkillRepository;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final DeveloperRepository developerRepository;
    private final SkillRepository skillRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository,
                              DeveloperRepository developerRepository,
                              SkillRepository skillRepository) {
        this.projectRepository = projectRepository;
        this.developerRepository = developerRepository;
        this.skillRepository = skillRepository;
    }

    @Override
    public List<ProjectResponse> getAllProjects() {
        return toResponseList(projectRepository.findAll());
    }

    @Override
    public ProjectResponse getProjectById(Long id) {
        Project project = projectRepository.findById(id).orElse(null);

        if(project == null) {
            return null;
        }

        return toResponse(project);
    }

    @Override
    public List<ProjectResponse> getProjectsBySkill(String skill) {
        return toResponseList(projectRepository.getProjectBySkill(skill));
    }

    @Override
    public List<ProjectResponse> getProjectsByDeveloperId(Long id) {
        return toResponseList(projectRepository.findByOwnerDeveloperId(id));
    }

    @Override
    public ProjectResponse createProject(CreateProjectRequestDTO request) {
        Developer owner = developerRepository.findById(request.getOwnerId()).orElse(null);

        if(owner == null) {
            return null;
        }

        Project project = new Project();
        copyFields(project, request, owner);

        return toResponse(projectRepository.save(project));
    }

    @Override
    public ProjectResponse replaceProject(Long id, CreateProjectRequestDTO request) {
        Project project = projectRepository.findById(id).orElse(null);
        Developer owner = developerRepository.findById(request.getOwnerId()).orElse(null);

        if(project == null || owner == null) {
            return null;
        }

        copyFields(project, request, owner);

        return toResponse(projectRepository.save(project));
    }

    @Override
    public ProjectResponse updateProject(Long id, PatchProjectRequestDTO request) {
        Project project = projectRepository.findById(id).orElse(null);

        if(project == null) {
            return null;
        }

        if(request.getOwnerId() != null) {
            Developer owner = developerRepository.findById(request.getOwnerId()).orElse(null);

            if(owner == null) {
                return null;
            }
            project.setOwner(owner);
        }

        if(request.getProjectTitle() != null) project.setProjectTitle(request.getProjectTitle());
        if(request.getDescription() != null) project.setDescription(request.getDescription());
        if(request.getGithubUrl() != null) project.setGithubUrl(request.getGithubUrl());
        if(request.getSkillIds() != null) setSkills(project, request.getSkillIds());

        return toResponse(projectRepository.save(project));
    }

    private void copyFields(Project project, CreateProjectRequestDTO request, Developer owner) {
        project.setProjectTitle(request.getProjectTitle());
        project.setDescription(request.getDescription());
        project.setGithubUrl(request.getGithubUrl());
        project.setOwner(owner);
        setSkills(project, request.getSkillIds());
    }

    private void setSkills(Project project, List<Long> skillIds) {
        if(project.getTechStack() != null) {
            project.getTechStack().clear();
        }

        if(skillIds != null) {
            project.setTechStack(skillRepository.findAllById(skillIds));
        }
    }

    private List<ProjectResponse> toResponseList(List<Project> projects) {
        List<ProjectResponse> responses = new ArrayList<>();

        for(Project project : projects) {
            responses.add(toResponse(project));
        }

        return responses;
    }

    private ProjectResponse toResponse(Project project) {
        ProjectResponse response = new ProjectResponse();
        response.setProjectId(project.getProjectId());
        response.setProjectTitle(project.getProjectTitle());
        response.setDescription(project.getDescription());
        response.setGithubUrl(project.getGithubUrl());
        response.setOwnerId(project.getOwner().getDeveloperId());
        response.setOwnerName(project.getOwner().getName());
        response.setCreatedAt(project.getCreatedAt());

        List<String> skills = new ArrayList<>();
        if(project.getTechStack() != null) {
            for(Skill skill : project.getTechStack()) {
                skills.add(skill.getName());
            }
        }
        response.setTechStack(skills);

        return response;
    }
}
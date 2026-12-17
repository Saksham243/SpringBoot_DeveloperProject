package com.devconnect.DevConnect.dto.project;

import jakarta.validation.constraints.Size;
import java.util.List;

// Omitted or null fields stay unchanged
public class PatchProjectRequestDTO {

    @Size(min = 1, message = "Title must not be empty")
    private String projectTitle;

    @Size(min = 1, message = "Description must not be empty")
    private String description;

    private String githubUrl;
    private Long ownerId;
    private List<Long> skillIds;

    public PatchProjectRequestDTO() {}

    public String getProjectTitle() { return projectTitle; }
    public void setProjectTitle(String projectTitle) { this.projectTitle = projectTitle; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getGithubUrl() { return githubUrl; }
    public void setGithubUrl(String githubUrl) { this.githubUrl = githubUrl; }
    public Long getOwnerId() { return ownerId; }
    public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }
    public List<Long> getSkillIds() { return skillIds; }
    public void setSkillIds(List<Long> skillIds) { this.skillIds = skillIds; }
}
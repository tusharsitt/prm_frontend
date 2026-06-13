package org.tushar.prm.frontend.dto.ai;

public class SkillMatchRequest {
    private Integer projectId;
    private String requirement;

    public SkillMatchRequest() {}

    public SkillMatchRequest(Integer projectId, String requirement) {
        this.projectId = projectId;
        this.requirement = requirement;
    }

    public Integer getProjectId() { return projectId; }
    public void setProjectId(Integer projectId) { this.projectId = projectId; }
    public String getRequirement() { return requirement; }
    public void setRequirement(String requirement) { this.requirement = requirement; }
}

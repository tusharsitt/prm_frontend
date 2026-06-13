package org.tushar.prm.frontend.dto.project;

import org.tushar.prm.frontend.dto.project.enums.ProjectHealth;
import org.tushar.prm.frontend.dto.project.enums.ProjectStatus;

public class ProjectResponse {

    private Integer id;
    private String name;
    private String description;
    private String startDate;
    private String endDate;
    private ProjectStatus status;
    private ProjectHealth health;
    private Integer managerId;
    private String managerName;
    private Integer totalStoryPoints;

    public ProjectResponse() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }

    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }

    public ProjectStatus getStatus() { return status; }
    public void setStatus(ProjectStatus status) { this.status = status; }

    public ProjectHealth getHealth() { return health; }
    public void setHealth(ProjectHealth health) { this.health = health; }

    public Integer getManagerId() { return managerId; }
    public void setManagerId(Integer managerId) { this.managerId = managerId; }

    public String getManagerName() { return managerName; }
    public void setManagerName(String managerName) { this.managerName = managerName; }

    public Integer getTotalStoryPoints() { return totalStoryPoints; }
    public void setTotalStoryPoints(Integer totalStoryPoints) { this.totalStoryPoints = totalStoryPoints; }
}

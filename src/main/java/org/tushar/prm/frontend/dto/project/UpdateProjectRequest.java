package org.tushar.prm.frontend.dto.project;

import org.tushar.prm.frontend.dto.project.enums.ProjectStatus;

public class UpdateProjectRequest {

    private final String name;
    private final String description;
    private final String startDate;
    private final String endDate;
    private final ProjectStatus status;
    private final Integer managerId;

    public UpdateProjectRequest(String name, String description, String startDate, String endDate, ProjectStatus status, Integer managerId) {
        this.name = name;
        this.description = description;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
        this.managerId = managerId;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getStartDate() { return startDate; }
    public String getEndDate() { return endDate; }
    public ProjectStatus getStatus() { return status; }
    public Integer getManagerId() { return managerId; }
}

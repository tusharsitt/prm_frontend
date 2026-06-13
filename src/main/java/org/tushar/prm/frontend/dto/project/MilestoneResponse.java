package org.tushar.prm.frontend.dto.project;

import org.tushar.prm.frontend.dto.project.enums.MilestoneStatus;

public class MilestoneResponse {

    private Integer id;
    private Integer projectId;
    private String name;
    private String dueDate;
    private Integer storyPoint;
    private MilestoneStatus status;

    public MilestoneResponse() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getProjectId() { return projectId; }
    public void setProjectId(Integer projectId) { this.projectId = projectId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }

    public Integer getStoryPoint() { return storyPoint; }
    public void setStoryPoint(Integer storyPoint) { this.storyPoint = storyPoint; }

    public MilestoneStatus getStatus() { return status; }
    public void setStatus(MilestoneStatus status) { this.status = status; }
}

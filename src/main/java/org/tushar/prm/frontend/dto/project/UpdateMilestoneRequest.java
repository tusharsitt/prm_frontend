package org.tushar.prm.frontend.dto.project;

import org.tushar.prm.frontend.dto.project.enums.MilestoneStatus;

public class UpdateMilestoneRequest {

    private final String name;
    private final String dueDate;
    private final Integer storyPoint;
    private final MilestoneStatus status;

    public UpdateMilestoneRequest(String name, String dueDate, Integer storyPoint, MilestoneStatus status) {
        this.name = name;
        this.dueDate = dueDate;
        this.storyPoint = storyPoint;
        this.status = status;
    }

    public String getName() { return name; }
    public String getDueDate() { return dueDate; }
    public Integer getStoryPoint() { return storyPoint; }
    public MilestoneStatus getStatus() { return status; }
}

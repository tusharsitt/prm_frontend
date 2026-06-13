package org.tushar.prm.frontend.dto.project;

public class CreateMilestoneRequest {

    private final String name;
    private final String dueDate;
    private final Integer storyPoint;

    public CreateMilestoneRequest(String name, String dueDate, Integer storyPoint) {
        this.name = name;
        this.dueDate = dueDate;
        this.storyPoint = storyPoint;
    }

    public String getName() { return name; }
    public String getDueDate() { return dueDate; }
    public Integer getStoryPoint() { return storyPoint; }
}

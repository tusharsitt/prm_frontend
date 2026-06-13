package org.tushar.prm.frontend.dto.timesheet;

public class TimesheetEntryResponse {

    private Integer id;
    private Integer projectId;
    private String projectName;
    private Integer hoursWorked;
    private String activityTags;

    public TimesheetEntryResponse() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getProjectId() { return projectId; }
    public void setProjectId(Integer projectId) { this.projectId = projectId; }

    public String getProjectName() { return projectName; }
    public void setProjectName(String projectName) { this.projectName = projectName; }

    public Integer getHoursWorked() { return hoursWorked; }
    public void setHoursWorked(Integer hoursWorked) { this.hoursWorked = hoursWorked; }

    public String getActivityTags() { return activityTags; }
    public void setActivityTags(String activityTags) { this.activityTags = activityTags; }
}

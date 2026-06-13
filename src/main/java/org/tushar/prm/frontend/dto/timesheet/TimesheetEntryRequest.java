package org.tushar.prm.frontend.dto.timesheet;

public class TimesheetEntryRequest {

    private final Integer projectId;
    private final Integer hoursWorked;
    private final String activityTags;

    public TimesheetEntryRequest(Integer projectId, Integer hoursWorked, String activityTags) {
        this.projectId = projectId;
        this.hoursWorked = hoursWorked;
        this.activityTags = activityTags;
    }

    public Integer getProjectId() { return projectId; }
    public Integer getHoursWorked() { return hoursWorked; }
    public String getActivityTags() { return activityTags; }
}

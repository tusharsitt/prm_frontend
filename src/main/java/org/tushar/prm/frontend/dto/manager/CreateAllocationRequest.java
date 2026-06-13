package org.tushar.prm.frontend.dto.manager;

public class CreateAllocationRequest {

    private final Integer userId;
    private final Integer projectId;
    private final String fromDate;
    private final String toDate;
    private final Integer bandwidthPercentage;

    public CreateAllocationRequest(Integer userId, Integer projectId, String fromDate, String toDate, Integer bandwidthPercentage) {
        this.userId = userId;
        this.projectId = projectId;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.bandwidthPercentage = bandwidthPercentage;
    }

    public Integer getUserId() { return userId; }
    public Integer getProjectId() { return projectId; }
    public String getFromDate() { return fromDate; }
    public String getToDate() { return toDate; }
    public Integer getBandwidthPercentage() { return bandwidthPercentage; }
}

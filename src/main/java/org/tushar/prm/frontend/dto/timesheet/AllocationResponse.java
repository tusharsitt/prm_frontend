package org.tushar.prm.frontend.dto.timesheet;

public class AllocationResponse {

    private Integer id;
    private Integer employeeId;
    private String employeeName;
    private Integer projectId;
    private String projectName;
    private String fromDate;
    private String toDate;
    private Integer bandwidthPercentage;

    public AllocationResponse() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getEmployeeId() { return employeeId; }
    public void setEmployeeId(Integer employeeId) { this.employeeId = employeeId; }

    public String getEmployeeName() { return employeeName; }
    public void setEmployeeName(String employeeName) { this.employeeName = employeeName; }

    public Integer getProjectId() { return projectId; }
    public void setProjectId(Integer projectId) { this.projectId = projectId; }

    public String getProjectName() { return projectName; }
    public void setProjectName(String projectName) { this.projectName = projectName; }

    public String getFromDate() { return fromDate; }
    public void setFromDate(String fromDate) { this.fromDate = fromDate; }

    public String getToDate() { return toDate; }
    public void setToDate(String toDate) { this.toDate = toDate; }

    public Integer getBandwidthPercentage() { return bandwidthPercentage; }
    public void setBandwidthPercentage(Integer bandwidthPercentage) { this.bandwidthPercentage = bandwidthPercentage; }
}

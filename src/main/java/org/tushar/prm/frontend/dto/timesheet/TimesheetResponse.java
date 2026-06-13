package org.tushar.prm.frontend.dto.timesheet;

import org.tushar.prm.frontend.dto.timesheet.enums.TimesheetStatus;

import java.util.List;

public class TimesheetResponse {

    private Integer id;
    private Integer employeeId;
    private String employeeName;
    private String weekStartDate;
    private String submittedDate;
    private TimesheetStatus status;
    private Integer totalHours;
    private List<TimesheetEntryResponse> entries;

    public TimesheetResponse() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getEmployeeId() { return employeeId; }
    public void setEmployeeId(Integer employeeId) { this.employeeId = employeeId; }

    public String getEmployeeName() { return employeeName; }
    public void setEmployeeName(String employeeName) { this.employeeName = employeeName; }

    public String getWeekStartDate() { return weekStartDate; }
    public void setWeekStartDate(String weekStartDate) { this.weekStartDate = weekStartDate; }

    public String getSubmittedDate() { return submittedDate; }
    public void setSubmittedDate(String submittedDate) { this.submittedDate = submittedDate; }

    public TimesheetStatus getStatus() { return status; }
    public void setStatus(TimesheetStatus status) { this.status = status; }

    public Integer getTotalHours() { return totalHours; }
    public void setTotalHours(Integer totalHours) { this.totalHours = totalHours; }

    public List<TimesheetEntryResponse> getEntries() { return entries; }
    public void setEntries(List<TimesheetEntryResponse> entries) { this.entries = entries; }
}

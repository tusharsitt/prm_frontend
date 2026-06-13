package org.tushar.prm.frontend.dto.timesheet;

import java.util.List;

public class SubmitTimesheetRequest {

    private final String weekStartDate;
    private final List<TimesheetEntryRequest> entries;

    public SubmitTimesheetRequest(String weekStartDate, List<TimesheetEntryRequest> entries) {
        this.weekStartDate = weekStartDate;
        this.entries = entries;
    }

    public String getWeekStartDate() { return weekStartDate; }
    public List<TimesheetEntryRequest> getEntries() { return entries; }
}

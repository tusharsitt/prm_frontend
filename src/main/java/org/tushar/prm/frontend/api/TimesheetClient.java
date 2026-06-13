package org.tushar.prm.frontend.api;

import org.tushar.prm.frontend.core.UserSession;
import org.tushar.prm.frontend.dto.timesheet.TimesheetResponse;

import java.util.List;

public class TimesheetClient extends BaseApiClient {

    public TimesheetClient(UserSession userSession) {
        super(userSession);
    }

    public TimesheetResponse getTimesheetById(int id) throws ApiException {
        return get("/timesheets/" + id, TimesheetResponse.class);
    }

    public List<TimesheetResponse> getTeamTimesheets(int managerId, String week) throws ApiException {
        return getList("/timesheets?managerId=" + managerId + "&week=" + week, TimesheetResponse.class);
    }
}

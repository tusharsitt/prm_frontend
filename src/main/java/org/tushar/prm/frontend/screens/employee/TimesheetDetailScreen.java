package org.tushar.prm.frontend.screens.employee;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.api.TimesheetClient;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.timesheet.TimesheetEntryResponse;
import org.tushar.prm.frontend.dto.timesheet.TimesheetResponse;

public class TimesheetDetailScreen implements ScreenState {

    private static final String SEPARATOR = "  ──────────────────────────────────────────────────────────────────";
    private final int timesheetId;

    public TimesheetDetailScreen(int timesheetId) {
        this.timesheetId = timesheetId;
    }

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("TIMESHEET DETAIL — ID #" + timesheetId);

        final TimesheetClient client = context.getApiFactory().getTimesheetClient();
        final TimesheetResponse ts;

        try {
            ts = client.getTimesheetById(timesheetId);
        } catch (ApiException e) {
            display.printError("Failed to load timesheet: " + e.getMessage());
            pause();
            context.setState(new ViewMyTimesheetsScreen());
            return;
        }

        display.printLine(String.format("  Week: %s   Status: %s",
                ts.getWeekStartDate() != null ? ts.getWeekStartDate() : "N/A",
                ts.getStatus() != null ? ts.getStatus().name() : "N/A"));
        display.printLine("");
        display.printLine(String.format("  %-20s %-6s %-30s", "Project", "Hrs", "Activity Tags"));
        display.printLine(SEPARATOR);

        int total = 0;
        if (ts.getEntries() != null) {
            for (TimesheetEntryResponse entry : ts.getEntries()) {
                int hrs = entry.getHoursWorked() != null ? entry.getHoursWorked() : 0;
                total += hrs;
                display.printLine(String.format("  %-20s %-6d %-30s",
                        truncate(entry.getProjectName(), 20),
                        hrs,
                        entry.getActivityTags() != null ? entry.getActivityTags() : ""
                ));
            }
        }
        display.printLine(SEPARATOR);
        display.printLine("  Total: " + total + " hrs");
        display.printLine("");
        display.prompt("Press [B] + Enter to go back...", context.getScanner());
        context.setState(new ViewMyTimesheetsScreen());
    }

    private String truncate(String value, int maxLen) {
        if (value == null) return "";
        return value.length() <= maxLen ? value : value.substring(0, maxLen - 1) + "…";
    }

    private void pause() {
        try { Thread.sleep(1200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

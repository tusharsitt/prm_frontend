package org.tushar.prm.frontend.screens.employee;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.api.EmployeeClient;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.timesheet.TimesheetResponse;

import java.util.List;

public class ViewMyTimesheetsScreen implements ScreenState {

    private static final String ROW_FORMAT = "%-6s %-14s %-12s %-10s";
    private static final String SEPARATOR = "  ──────────────────────────────────────────────────";

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("MY TIMESHEETS");

        final EmployeeClient client = context.getApiFactory().getEmployeeClient();
        final List<TimesheetResponse> timesheets;

        try {
            timesheets = client.getMyTimesheets();
        } catch (ApiException e) {
            display.printError("Failed to load timesheets: " + e.getMessage());
            pause();
            context.setState(new EmployeeMenuScreen());
            return;
        }

        if (timesheets.isEmpty()) {
            display.printLine("  No timesheets found.");
        } else {
            display.printLine(String.format(ROW_FORMAT, "ID", "Week Start", "Status", "Total Hrs"));
            display.printLine(SEPARATOR);
            for (TimesheetResponse ts : timesheets) {
                display.printLine(String.format(ROW_FORMAT,
                        ts.getId(),
                        ts.getWeekStartDate() != null ? ts.getWeekStartDate() : "N/A",
                        ts.getStatus() != null ? ts.getStatus().name() : "N/A",
                        ts.getTotalHours() != null ? ts.getTotalHours() + " hrs" : "0 hrs"
                ));
            }
            display.printLine(SEPARATOR);
        }

        display.printLine("");
        display.printLine("  [V] View week details    [B] Back");
        display.printLine("");

        final String input = display.prompt("Enter option: ", context.getScanner());
        if ("V".equalsIgnoreCase(input.trim())) {
            final String idInput = display.prompt("Enter Timesheet ID: ", context.getScanner());
            try {
                int id = Integer.parseInt(idInput.trim());
                context.setState(new TimesheetDetailScreen(id));
            } catch (NumberFormatException e) {
                display.printError("Invalid ID.");
                pause();
                context.setState(new ViewMyTimesheetsScreen());
            }
        } else {
            context.setState(new EmployeeMenuScreen());
        }
    }

    private void pause() {
        try { Thread.sleep(1200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

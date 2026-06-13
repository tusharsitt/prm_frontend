package org.tushar.prm.frontend.screens.manager;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.api.TimesheetClient;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.timesheet.TimesheetEntryResponse;
import org.tushar.prm.frontend.dto.timesheet.TimesheetResponse;
import org.tushar.prm.frontend.screens.employee.TimesheetDetailScreen;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ManagerTimesheetsScreen implements ScreenState {

    private static final String SEPARATOR = "  ──────────────────────────────────────────────────────────────";
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("TIMESHEETS — MY TEAM");

        final String currentWeek = LocalDate.now().format(DATE_FMT);
        final String weekInput = display.prompt(
                "Filter by week (DD-MM-YYYY) or press Enter for current week [" + currentWeek + "]: ",
                context.getScanner());

        final String week = weekInput.trim().isEmpty() ? currentWeek : weekInput.trim();
        final int managerId = context.getUserSession().getUserId();

        final TimesheetClient client = context.getApiFactory().getTimesheetClient();
        final List<TimesheetResponse> timesheets;
        try {
            timesheets = client.getTeamTimesheets(managerId, week);
        } catch (ApiException e) {
            display.printError("Failed to load timesheets: " + e.getMessage());
            pause();
            context.setState(new ManagerMenuScreen());
            return;
        }

        display.printLine("");
        display.printLine(String.format("  %-6s %-22s %-22s %-8s %-12s", "ID", "Employee", "Project", "Hrs", "Status"));
        display.printLine(SEPARATOR);

        if (timesheets.isEmpty()) {
            display.printLine("  (no timesheets found for week " + week + ")");
        } else {
            for (TimesheetResponse ts : timesheets) {
                if (ts.getEntries() != null && !ts.getEntries().isEmpty()) {
                    for (TimesheetEntryResponse entry : ts.getEntries()) {
                        display.printLine(String.format("  %-6s %-22s %-22s %-8s %-12s",
                                ts.getId(),
                                truncate(ts.getEmployeeName(), 22),
                                truncate(entry.getProjectName(), 22),
                                entry.getHoursWorked() != null ? entry.getHoursWorked() : 0,
                                ts.getStatus() != null ? ts.getStatus().name() : "N/A"
                        ));
                    }
                } else {
                    // Timesheet exists but no entries (e.g., MISSED)
                    display.printLine(String.format("  %-6s %-22s %-22s %-8s %-12s",
                            ts.getId(),
                            truncate(ts.getEmployeeName(), 22),
                            "(none)",
                            0,
                            ts.getStatus() != null ? ts.getStatus().name() : "N/A"
                    ));
                }
            }
        }
        display.printLine(SEPARATOR);

        display.printLine("");
        display.printLine("  [V] View employee timesheet detail     [B] Back");
        display.printLine("");

        final String input = display.prompt("Enter option: ", context.getScanner());
        if ("V".equalsIgnoreCase(input.trim())) {
            final String idInput = display.prompt("Enter Timesheet ID: ", context.getScanner());
            try {
                int id = Integer.parseInt(idInput.trim());
                context.setState(new TimesheetDetailScreen(id));
            } catch (NumberFormatException e) {
                display.printError("Invalid Timesheet ID.");
                pause();
                context.setState(new ManagerTimesheetsScreen());
            }
        } else {
            context.setState(new ManagerMenuScreen());
        }
    }

    private String truncate(String value, int maxLen) {
        if (value == null) return "";
        return value.length() <= maxLen ? value : value.substring(0, maxLen - 1) + "…";
    }

    private void pause() {
        try { Thread.sleep(1200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

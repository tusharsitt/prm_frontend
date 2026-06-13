package org.tushar.prm.frontend.screens.employee;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.api.EmployeeClient;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.timesheet.AllocationResponse;
import org.tushar.prm.frontend.dto.timesheet.SubmitTimesheetRequest;
import org.tushar.prm.frontend.dto.timesheet.TimesheetEntryRequest;

import java.util.ArrayList;
import java.util.List;

public class SubmitTimesheetScreen implements ScreenState {

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("SUBMIT TIMESHEET");

        final String weekStart = display.prompt("Week Start Date (YYYY-MM-DD, or B to go back): ", context.getScanner());
        if ("B".equalsIgnoreCase(weekStart.trim())) {
            context.setState(new EmployeeMenuScreen());
            return;
        }

        final EmployeeClient client = context.getApiFactory().getEmployeeClient();
        final List<AllocationResponse> allocations;

        try {
            allocations = client.getMyAllocations();
        } catch (ApiException e) {
            display.printError("Failed to fetch allocations: " + e.getMessage());
            pause();
            context.setState(new EmployeeMenuScreen());
            return;
        }

        if (allocations.isEmpty()) {
            display.printError("You have no active project allocations. Cannot submit timesheet.");
            display.prompt("Press Enter to go back...", context.getScanner());
            context.setState(new EmployeeMenuScreen());
            return;
        }

        display.printLine("");
        display.printLine("  You are allocated to " + allocations.size() + " project(s). Enter hours for each:");
        display.printLine("  ────────────────────────────────────────────────────");

        final List<TimesheetEntryRequest> entries = new ArrayList<>();

        for (AllocationResponse alloc : allocations) {
            display.printLine(String.format("%n  Project: %s (ID: %d) — Allocation: %d%%",
                    alloc.getProjectName(), alloc.getProjectId(), alloc.getBandwidthPercentage()));

            final String hoursInput = display.prompt("  Hours worked this week: ", context.getScanner());
            final int hours;
            try {
                hours = Integer.parseInt(hoursInput.trim());
                if (hours < 0) throw new NumberFormatException();
            } catch (NumberFormatException e) {
                display.printError("Invalid hours. Must be a non-negative number. Aborting.");
                pause();
                context.setState(new EmployeeMenuScreen());
                return;
            }

            final String tags = display.prompt("  Activity Tags (optional, e.g. 'Backend, Bug Fix'): ", context.getScanner());
            entries.add(new TimesheetEntryRequest(alloc.getProjectId(), hours, tags.trim().isEmpty() ? null : tags.trim()));
        }

        final SubmitTimesheetRequest request = new SubmitTimesheetRequest(weekStart.trim(), entries);

        try {
            client.submitTimesheet(request);
            display.printSuccess("Timesheet submitted successfully.");
        } catch (ApiException e) {
            display.printError("Failed to submit timesheet: " + e.getMessage());
        }

        display.prompt("Press Enter to continue...", context.getScanner());
        context.setState(new EmployeeMenuScreen());
    }

    private void pause() {
        try { Thread.sleep(1200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

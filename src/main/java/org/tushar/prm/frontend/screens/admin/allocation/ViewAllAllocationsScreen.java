package org.tushar.prm.frontend.screens.admin.allocation;

import org.tushar.prm.frontend.api.AllocationClient;
import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.timesheet.AllocationResponse;
import org.tushar.prm.frontend.screens.admin.AdminMenuScreen;

import java.util.List;

public class ViewAllAllocationsScreen implements ScreenState {

    private static final String ROW_FORMAT = "  %-4s %-20s %-20s %-6s %-12s %-12s";
    private static final String SEPARATOR = "  ─────────────────────────────────────────────────────────────────────────────────";

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("ALL ALLOCATIONS");

        final AllocationClient client = context.getApiFactory().getAllocationClient();
        final List<AllocationResponse> allocations;

        try {
            allocations = client.getAllAllocations();
        } catch (ApiException e) {
            display.printError("Failed to load allocations: " + e.getMessage());
            pause();
            context.setState(new AdminMenuScreen());
            return;
        }

        if (allocations.isEmpty()) {
            display.printLine("  No allocations found.");
        } else {
            display.printLine(String.format(ROW_FORMAT, "ID", "Employee", "Project", "%", "From", "To"));
            display.printLine(SEPARATOR);

            for (AllocationResponse alloc : allocations) {
                display.printLine(String.format(ROW_FORMAT,
                        alloc.getId(),
                        truncate(alloc.getEmployeeName(), 20),
                        truncate(alloc.getProjectName(), 20),
                        alloc.getBandwidthPercentage() != null ? alloc.getBandwidthPercentage() : 0,
                        alloc.getFromDate() != null ? alloc.getFromDate() : "N/A",
                        alloc.getToDate() != null ? alloc.getToDate() : "Open"
                ));
            }
            display.printLine(SEPARATOR);
            display.printLine("  Total Allocations: " + allocations.size());
        }

        display.printLine("");
        display.prompt("Press Enter to go back...", context.getScanner());
        context.setState(new AdminMenuScreen());
    }

    private String truncate(String value, int maxLen) {
        if (value == null) return "";
        return value.length() <= maxLen ? value : value.substring(0, maxLen - 1) + "…";
    }

    private void pause() {
        try { Thread.sleep(1200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

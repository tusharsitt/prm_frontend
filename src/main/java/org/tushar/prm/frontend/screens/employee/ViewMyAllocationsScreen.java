package org.tushar.prm.frontend.screens.employee;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.api.EmployeeClient;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.timesheet.AllocationResponse;

import java.util.List;

public class ViewMyAllocationsScreen implements ScreenState {

    private static final String ROW_FORMAT = "%-25s %-6s %-14s %-14s";
    private static final String SEPARATOR = "  ────────────────────────────────────────────────────────";

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("MY ALLOCATIONS");

        final EmployeeClient client = context.getApiFactory().getEmployeeClient();
        final List<AllocationResponse> allocations;

        try {
            allocations = client.getMyAllocations();
        } catch (ApiException e) {
            display.printError("Failed to load allocations: " + e.getMessage());
            pause();
            context.setState(new EmployeeMenuScreen());
            return;
        }

        if (allocations.isEmpty()) {
            display.printLine("  No allocations found.");
        } else {
            display.printLine(String.format(ROW_FORMAT, "Project", "%", "From", "To"));
            display.printLine(SEPARATOR);

            int totalBandwidth = 0;
            for (AllocationResponse alloc : allocations) {
                int bw = alloc.getBandwidthPercentage() != null ? alloc.getBandwidthPercentage() : 0;
                totalBandwidth += bw;
                display.printLine(String.format(ROW_FORMAT,
                        truncate(alloc.getProjectName(), 25),
                        bw + "%",
                        alloc.getFromDate() != null ? alloc.getFromDate() : "N/A",
                        alloc.getToDate() != null ? alloc.getToDate() : "N/A"
                ));
            }
            display.printLine(SEPARATOR);
            display.printLine("  Total Utilisation: " + totalBandwidth + "%");
        }

        display.printLine("");
        display.printLine("  [B] Back");
        display.printLine("");
        display.prompt("Enter option: ", context.getScanner());
        context.setState(new EmployeeMenuScreen());
    }

    private String truncate(String value, int maxLen) {
        if (value == null) return "";
        return value.length() <= maxLen ? value : value.substring(0, maxLen - 1) + "…";
    }

    private void pause() {
        try { Thread.sleep(1200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

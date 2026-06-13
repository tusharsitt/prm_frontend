package org.tushar.prm.frontend.screens.manager;

import org.tushar.prm.frontend.api.AllocationClient;
import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.api.ProjectClient;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.timesheet.AllocationResponse;

import java.util.List;

public class EndAllocationScreen implements ScreenState {

    private static final String SEPARATOR = "  ──────────────────────────────────────────────────────";

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("END ALLOCATION");

        final String projectInput = display.prompt("Enter Project ID (or B to go back): ", context.getScanner());
        if ("B".equalsIgnoreCase(projectInput.trim())) {
            context.setState(new AllocateResourceMenu());
            return;
        }

        final int projectId;
        try {
            projectId = Integer.parseInt(projectInput.trim());
        } catch (NumberFormatException e) {
            display.printError("Invalid Project ID.");
            pause();
            context.setState(new EndAllocationScreen());
            return;
        }

        final ProjectClient projectClient = context.getApiFactory().getProjectClient();
        final List<AllocationResponse> allocations;
        try {
            allocations = projectClient.getAllocationsForProject(projectId);
        } catch (ApiException e) {
            display.printError("Failed to load allocations: " + e.getMessage());
            pause();
            context.setState(new EndAllocationScreen());
            return;
        }

        if (allocations.isEmpty()) {
            display.printLine("  No active allocations found for this project.");
            display.prompt("Press Enter to go back...", context.getScanner());
            context.setState(new AllocateResourceMenu());
            return;
        }

        display.printLine("");
        display.printLine("  Active Allocations:");
        display.printLine(String.format("  %-4s %-20s %-6s %-14s %-14s", "#", "Employee", "%", "From", "To"));
        display.printLine(SEPARATOR);
        for (int i = 0; i < allocations.size(); i++) {
            final AllocationResponse a = allocations.get(i);
            display.printLine(String.format("  %-4d %-20s %-6d %-14s %-14s",
                    i + 1,
                    truncate(a.getEmployeeName(), 20),
                    a.getBandwidthPercentage() != null ? a.getBandwidthPercentage() : 0,
                    a.getFromDate() != null ? a.getFromDate() : "N/A",
                    a.getToDate() != null ? a.getToDate() : "Open"
            ));
        }
        display.printLine(SEPARATOR);

        final String choice = display.prompt("Select allocation # to end (or B to go back): ", context.getScanner());
        if ("B".equalsIgnoreCase(choice.trim())) {
            context.setState(new AllocateResourceMenu());
            return;
        }

        final int index;
        try {
            index = Integer.parseInt(choice.trim()) - 1;
            if (index < 0 || index >= allocations.size()) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            display.printError("Invalid selection.");
            pause();
            context.setState(new EndAllocationScreen());
            return;
        }

        final AllocationResponse selected = allocations.get(index);
        display.printLine(String.format("%n  End %s's allocation on this project?", selected.getEmployeeName()));

        final String confirm = display.prompt("  [Y] Yes, End Now    [B] Back: ", context.getScanner());
        if ("Y".equalsIgnoreCase(confirm.trim())) {
            final AllocationClient client = context.getApiFactory().getAllocationClient();
            try {
                client.endAllocation(selected.getId());
                display.printSuccess("Allocation ended successfully.");
            } catch (ApiException e) {
                display.printError("Failed to end allocation: " + e.getMessage());
            }
        }

        display.prompt("Press Enter to continue...", context.getScanner());
        context.setState(new AllocateResourceMenu());
    }

    private String truncate(String value, int maxLen) {
        if (value == null) return "";
        return value.length() <= maxLen ? value : value.substring(0, maxLen - 1) + "…";
    }

    private void pause() {
        try { Thread.sleep(1200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

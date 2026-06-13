package org.tushar.prm.frontend.screens.manager;

import org.tushar.prm.frontend.api.AllocationClient;
import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.manager.CreateAllocationRequest;

public class DirectAllocationScreen implements ScreenState {

    private final Integer prefillProjectId;
    private final Integer prefillEmployeeId;

    public DirectAllocationScreen() {
        this(null, null);
    }

    public DirectAllocationScreen(Integer prefillProjectId, Integer prefillEmployeeId) {
        this.prefillProjectId = prefillProjectId;
        this.prefillEmployeeId = prefillEmployeeId;
    }

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("DIRECT ALLOCATION");

        String projectInput = prefillProjectId != null ? String.valueOf(prefillProjectId) : "";
        if (prefillProjectId == null) {
            projectInput = display.prompt("Project ID (or B to go back): ", context.getScanner());
            if ("B".equalsIgnoreCase(projectInput.trim())) {
                context.setState(new AllocateResourceMenu());
                return;
            }
        } else {
            display.printLine("Project ID: " + prefillProjectId);
        }

        String employeeInput = prefillEmployeeId != null ? String.valueOf(prefillEmployeeId) : "";
        if (prefillEmployeeId == null) {
            employeeInput = display.prompt("Employee ID: ", context.getScanner());
        } else {
            display.printLine("Employee ID: " + prefillEmployeeId);
        }

        final String bandwidthInput = display.prompt("Utilisation % (1-100): ", context.getScanner());
        final String fromDate = display.prompt("From Date (YYYY-MM-DD): ", context.getScanner());
        final String toDate = display.prompt("To Date (YYYY-MM-DD, or leave blank): ", context.getScanner());

        final int projectId;
        final int employeeId;
        final int bandwidth;
        try {
            projectId = Integer.parseInt(projectInput.trim());
            employeeId = Integer.parseInt(employeeInput.trim());
            bandwidth = Integer.parseInt(bandwidthInput.trim());
        } catch (NumberFormatException e) {
            display.printError("Invalid numeric input. Please check Project ID, Employee ID, and Utilisation %.");
            pause();
            context.setState(new DirectAllocationScreen(prefillProjectId, prefillEmployeeId));
            return;
        }

        final String toDateValue = toDate.trim().isEmpty() ? null : toDate.trim();
        final CreateAllocationRequest request = new CreateAllocationRequest(
                employeeId, projectId, fromDate.trim(), toDateValue, bandwidth);

        final AllocationClient client = context.getApiFactory().getAllocationClient();
        try {
            client.createAllocation(request);
            display.printSuccess("Allocation created successfully.");
        } catch (ApiException e) {
            display.printError("Failed to create allocation: " + e.getMessage());
        }

        display.prompt("Press Enter to continue...", context.getScanner());
        context.setState(new AllocateResourceMenu());
    }

    private void pause() {
        try { Thread.sleep(1200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

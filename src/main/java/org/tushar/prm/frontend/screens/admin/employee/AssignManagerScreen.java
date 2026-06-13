package org.tushar.prm.frontend.screens.admin.employee;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.api.EmployeeClient;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.employee.AssignManagerRequest;

/**
 * Screen 3.1.5 — Assign Manager.
 *
 * <p>Prompts the admin for an employee user ID and a manager user ID,
 * then calls {@code PUT /v1/api/employees/{id}/manager} to link them.
 * The server validates that the target user actually has the MANAGER role.
 */
public class AssignManagerScreen implements ScreenState {

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("ASSIGN MANAGER");

        display.printLine("");

        final String empInput = display.prompt("Employee User ID (or B to go back): ", context.getScanner());
        if ("B".equalsIgnoreCase(empInput.trim())) {
            context.setState(new ManageEmployeesMenu());
            return;
        }

        final int employeeId;
        try {
            employeeId = Integer.parseInt(empInput.trim());
        } catch (NumberFormatException e) {
            display.printError("Invalid Employee ID — please enter a number.");
            pause();
            return; // re-render
        }

        final String mgrInput = display.prompt("Manager User ID  : ", context.getScanner());
        if ("B".equalsIgnoreCase(mgrInput.trim())) {
            context.setState(new ManageEmployeesMenu());
            return;
        }

        final int managerId;
        try {
            managerId = Integer.parseInt(mgrInput.trim());
        } catch (NumberFormatException e) {
            display.printError("Invalid Manager ID — please enter a number.");
            pause();
            return; // re-render
        }

        saveAssignment(employeeId, managerId, context);
    }

    // -------------------------------------------------------------------------
    // Private helpers
    // -------------------------------------------------------------------------

    private void saveAssignment(int employeeId, int managerId, ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        final EmployeeClient client = context.getApiFactory().getEmployeeClient();

        display.printLine("");
        display.printLine("  ──────────────────────────────────────────────");

        try {
            client.assignManager(employeeId, new AssignManagerRequest(managerId));
            display.printSuccess("Manager assigned successfully. ✓");
        } catch (ApiException e) {
            display.printError("Assignment failed: " + e.getMessage());
        }

        display.printLine("");
        display.prompt("Press Enter to go back...", context.getScanner());
        context.setState(new ManageEmployeesMenu());
    }

    private void pause() {
        try { Thread.sleep(1000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

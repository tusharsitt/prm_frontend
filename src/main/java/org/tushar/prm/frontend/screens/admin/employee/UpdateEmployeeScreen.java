package org.tushar.prm.frontend.screens.admin.employee;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.api.EmployeeClient;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.employee.UpdateEmployeeRequest;
import org.tushar.prm.frontend.dto.employee.enums.Department;

import java.util.List;


public class UpdateEmployeeScreen implements ScreenState {

    private static final Department[] DEPARTMENTS = Department.values();

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("UPDATE EMPLOYEE");

        final String idInput = display.prompt("Enter Employee ID (or B to go back): ", context.getScanner());
        if ("B".equalsIgnoreCase(idInput.trim())) {
            context.setState(new ManageEmployeesMenu());
            return;
        }

        final int employeeId;
        try {
            employeeId = Integer.parseInt(idInput.trim());
        } catch (NumberFormatException e) {
            display.printError("Invalid ID — please enter a number.");
            pause();
            return; // re-render
        }

        selectAndUpdate(employeeId, context);
    }


    private void selectAndUpdate(int employeeId, ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();

        display.printLine("");
        display.printLine("  Select new Department:");
        display.printLine("  ──────────────────────────────────────────────");

        for (int i = 0; i < DEPARTMENTS.length; i++) {
            display.printLine(String.format("  %d. %s", i + 1, DEPARTMENTS[i].name()));
        }
        display.printLine(String.format("  %d. Back (no change)", DEPARTMENTS.length + 1));
        display.printLine("");

        final String choice = display.prompt("Enter choice: ", context.getScanner());

        final int index;
        try {
            index = Integer.parseInt(choice.trim()) - 1;
        } catch (NumberFormatException e) {
            display.printError("Invalid choice.");
            pause();
            context.setState(new ManageEmployeesMenu());
            return;
        }

        // "Back" option
        if (index == DEPARTMENTS.length) {
            context.setState(new ManageEmployeesMenu());
            return;
        }

        if (index < 0 || index >= DEPARTMENTS.length) {
            display.printError("Choice out of range.");
            pause();
            context.setState(new ManageEmployeesMenu());
            return;
        }

        final Department selected = DEPARTMENTS[index];
        callUpdate(employeeId, selected, context);
    }

    private void callUpdate(int employeeId, Department selected, ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        final EmployeeClient client = context.getApiFactory().getEmployeeClient();

        try {
            client.updateEmployee(employeeId, new UpdateEmployeeRequest(selected.name()));
            display.printSuccess("Employee #" + employeeId + " department updated to " + selected.name() + ".");
        } catch (ApiException e) {
            display.printError("Update failed: " + e.getMessage());
        }

        pause();
        context.setState(new ManageEmployeesMenu());
    }

    private void pause() {
        try { Thread.sleep(1200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

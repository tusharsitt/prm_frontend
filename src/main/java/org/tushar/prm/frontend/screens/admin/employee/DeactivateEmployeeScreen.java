package org.tushar.prm.frontend.screens.admin.employee;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.api.EmployeeClient;
import org.tushar.prm.frontend.api.UserClient;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.employee.EmployeeResponse;

import java.util.List;

public class DeactivateEmployeeScreen implements ScreenState {

    private static final String ROW_FORMAT = "  %-6s %-22s %-12s %-10s";
    private static final String SEPARATOR  = "  ──────────────────────────────────────────────────────";

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("DEACTIVATE EMPLOYEE");

        final EmployeeClient empClient = context.getApiFactory().getEmployeeClient();
        final List<EmployeeResponse> employees;

        try {
            employees = empClient.getAllEmployees();
        } catch (ApiException e) {
            display.printError("Failed to load employees: " + e.getMessage());
            pause();
            context.setState(new ManageEmployeesMenu());
            return;
        }

        // Show employee list
        display.printLine(String.format(ROW_FORMAT, "ID", "Name", "Department", "Status"));
        display.printLine(SEPARATOR);
        for (EmployeeResponse emp : employees) {
            display.printLine(String.format(ROW_FORMAT,
                    emp.getId(),
                    truncate(emp.getName(), 22),
                    emp.getDepartment() != null ? emp.getDepartment().name() : "N/A",
                    emp.getStatus() != null ? emp.getStatus() : "N/A"
            ));
        }
        display.printLine(SEPARATOR);

        display.printLine("");
        final String idInput = display.prompt("Enter Employee ID to deactivate (or B to go back): ", context.getScanner());
        if ("B".equalsIgnoreCase(idInput.trim())) {
            context.setState(new ManageEmployeesMenu());
            return;
        }

        final int userId;
        try {
            userId = Integer.parseInt(idInput.trim());
        } catch (NumberFormatException e) {
            display.printError("Invalid ID.");
            pause();
            context.setState(new DeactivateEmployeeScreen());
            return;
        }

        // Find employee name for confirmation message
        final String empName = employees.stream()
                .filter(e -> e.getId() != null && e.getId().equals(userId))
                .map(EmployeeResponse::getName)
                .findFirst()
                .orElse("ID " + userId);

        display.printLine("");
        display.printLine("  ⚠  You are about to deactivate: " + empName);
        display.printLine("     This will block login access and end all active allocations.");
        display.printLine("     Employee records (timesheets, skills) are preserved.");
        display.printLine("");

        final String confirm = display.prompt("  Confirm? [Y] Yes    [B] Back: ", context.getScanner());
        if (!"Y".equalsIgnoreCase(confirm.trim())) {
            context.setState(new ManageEmployeesMenu());
            return;
        }

        final UserClient userClient = context.getApiFactory().getUserClient();
        try {
            userClient.deactivateUser(userId);
            display.printSuccess(empName + " has been deactivated successfully.");
        } catch (ApiException e) {
            display.printError("Failed to deactivate: " + e.getMessage());
        }

        display.prompt("Press Enter to continue...", context.getScanner());
        context.setState(new ManageEmployeesMenu());
    }

    private String truncate(String value, int maxLen) {
        if (value == null) return "";
        return value.length() <= maxLen ? value : value.substring(0, maxLen - 1) + "…";
    }

    private void pause() {
        try { Thread.sleep(1200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

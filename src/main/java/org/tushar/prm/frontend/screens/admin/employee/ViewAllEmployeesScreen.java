package org.tushar.prm.frontend.screens.admin.employee;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.api.EmployeeClient;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.employee.EmployeeResponse;
import org.tushar.prm.frontend.dto.employee.enums.Department;

import java.util.List;

/**
 * Screen 3.1.1 — View All Employees.
 *
 * <p>Displays a formatted table of all employees with ID, name, department,
 * and current status. A summary footer shows total, allocated, and bench counts.
 */
public class ViewAllEmployeesScreen implements ScreenState {

    private static final String ROW_FORMAT  = "%-6s %-22s %-12s %-12s";
    private static final String SEPARATOR   = "──────────────────────────────────────────────────────";

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("ALL EMPLOYEES");

        final EmployeeClient client = context.getApiFactory().getEmployeeClient();
        final List<EmployeeResponse> employees;

        try {
            employees = client.getAllEmployees();
        } catch (ApiException e) {
            display.printError("Failed to load employees: " + e.getMessage());
            pause();
            context.setState(new ManageEmployeesMenu());
            return;
        }

        displayTable(employees, display);
        display.printLine("");
        display.printLine("  [B] Back");
        display.printLine("");

        final String input = display.prompt("Enter option: ", context.getScanner());
        if ("B".equalsIgnoreCase(input.trim())) {
            context.setState(new ManageEmployeesMenu());
        }
        // Any other input → re-render the same screen
    }

    // -------------------------------------------------------------------------
    // Private helpers
    // -------------------------------------------------------------------------

    private void displayTable(List<EmployeeResponse> employees, DisplayHandler display) {
        display.printLine(String.format(ROW_FORMAT, "ID", "Name", "Department", "Status"));
        display.printLine(SEPARATOR);

        for (EmployeeResponse emp : employees) {
            display.printLine(String.format(ROW_FORMAT,
                    emp.getId(),
                    truncate(emp.getName(), 22),
                    abbrevDept(emp.getDepartment()),
                    statusLabel(emp.getStatus())
            ));
        }

        display.printLine(SEPARATOR);
        display.printLine(buildSummary(employees));
    }

    private String buildSummary(List<EmployeeResponse> employees) {
        final long allocated = employees.stream()
                .filter(e -> "ALLOCATED".equalsIgnoreCase(e.getStatus()))
                .count();
        final long bench = employees.stream()
                .filter(e -> "BENCH".equalsIgnoreCase(e.getStatus()))
                .count();
        return String.format("Total: %d   |   Allocated: %d   |   Bench: %d",
                employees.size(), allocated, bench);
    }

    private String abbrevDept(Department dept) {
        if (dept == null) return "N/A";
        return switch (dept) {
            case SOFTWARE_DEVELOPMENT -> "SW Dev";
            case CYBER_SECURITY       -> "CyberSec";
            case MANAGEMENT           -> "Mgmt";
            case OPERATIONS           -> "Ops";
            case HUMAN_RESOURCE       -> "HR";
            case IT                   -> "IT";
        };
    }

    private String statusLabel(String status) {
        if (status == null) return "N/A";
        return status;
    }

    private String truncate(String value, int maxLen) {
        if (value == null) return "";
        return value.length() <= maxLen ? value : value.substring(0, maxLen - 1) + "…";
    }

    private void pause() {
        try { Thread.sleep(1200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

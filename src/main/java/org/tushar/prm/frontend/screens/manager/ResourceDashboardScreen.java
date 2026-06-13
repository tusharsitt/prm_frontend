package org.tushar.prm.frontend.screens.manager;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.api.ManagerClient;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.employee.EmployeeResponse;

import java.util.List;

public class ResourceDashboardScreen implements ScreenState {

    private static final String SEPARATOR = "  ──────────────────────────────────────────────────────────";

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("RESOURCE DASHBOARD");

        final ManagerClient client = context.getApiFactory().getManagerClient();
        final List<EmployeeResponse> employees;

        try {
            employees = client.getMyEmployees();
        } catch (ApiException e) {
            display.printError("Failed to load employees: " + e.getMessage());
            pause();
            context.setState(new ManagerMenuScreen());
            return;
        }

        // Split into bench (no allocations or inactive) and active
        final List<EmployeeResponse> bench = employees.stream()
                .filter(e -> "BENCH".equalsIgnoreCase(e.getStatus()) || e.getStatus() == null)
                .toList();
        final List<EmployeeResponse> active = employees.stream()
                .filter(e -> !"BENCH".equalsIgnoreCase(e.getStatus()) && e.getStatus() != null)
                .toList();

        // ON BENCH
        display.printLine("");
        display.printLine("  ON BENCH (" + bench.size() + " available)");
        display.printLine(SEPARATOR);
        display.printLine(String.format("  %-6s %-22s %-12s", "ID", "Name", "Department"));
        display.printLine(SEPARATOR);
        for (EmployeeResponse emp : bench) {
            display.printLine(String.format("  %-6s %-22s %-12s",
                    emp.getId(), truncate(emp.getName(), 22),
                    emp.getDepartment() != null ? emp.getDepartment().name() : "N/A"));
        }

        // ACTIVE
        display.printLine("");
        display.printLine("  ACTIVE EMPLOYEES");
        display.printLine(SEPARATOR);
        display.printLine(String.format("  %-6s %-22s %-10s", "ID", "Name", "Status"));
        display.printLine(SEPARATOR);
        for (EmployeeResponse emp : active) {
            display.printLine(String.format("  %-6s %-22s %-10s",
                    emp.getId(), truncate(emp.getName(), 22),
                    emp.getStatus() != null ? emp.getStatus() : "N/A"));
        }
        display.printLine(SEPARATOR);
        display.printLine("  Bench: " + bench.size() + "   |   Active: " + active.size());

        display.printLine("");
        display.printLine("  [D] Drill into employee details     [B] Back");
        display.printLine("");

        final String input = display.prompt("Enter option: ", context.getScanner());
        if ("D".equalsIgnoreCase(input.trim())) {
            final String idInput = display.prompt("Enter Employee ID: ", context.getScanner());
            try {
                int id = Integer.parseInt(idInput.trim());
                context.setState(new EmployeeDetailScreen(id));
            } catch (NumberFormatException e) {
                display.printError("Invalid ID.");
                pause();
                context.setState(new ResourceDashboardScreen());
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

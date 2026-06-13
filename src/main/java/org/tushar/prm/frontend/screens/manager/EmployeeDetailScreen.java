package org.tushar.prm.frontend.screens.manager;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.api.EmployeeClient;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.employee.EmployeeResponse;
import org.tushar.prm.frontend.dto.employee.EmployeeSkillResponse;

import java.util.List;

public class EmployeeDetailScreen implements ScreenState {

    private final int employeeId;

    public EmployeeDetailScreen(int employeeId) {
        this.employeeId = employeeId;
    }

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();

        final EmployeeClient client = context.getApiFactory().getEmployeeClient();

        final EmployeeResponse emp;
        try {
            emp = client.getEmployeeById(employeeId);
        } catch (ApiException e) {
            display.printError("Failed to load employee: " + e.getMessage());
            pause();
            context.setState(new ResourceDashboardScreen());
            return;
        }

        display.printHeader("── " + emp.getName() + " ───────────────────────────────────");
        display.printLine(String.format("  Department     : %s", emp.getDepartment() != null ? emp.getDepartment().name() : "N/A"));
        display.printLine(String.format("  Current Status : %s", emp.getStatus() != null ? emp.getStatus() : "N/A"));
        display.printLine(String.format("  Manager        : %s", emp.getManagerName() != null ? emp.getManagerName() : "N/A"));

        // Skills
        display.printLine("");
        display.printLine("  Profile Skills:");
        try {
            final List<EmployeeSkillResponse> skills = client.getEmployeeSkills(employeeId);
            if (skills.isEmpty()) {
                display.printLine("    (none)");
            } else {
                for (EmployeeSkillResponse skill : skills) {
                    display.printLine(String.format("    - %s (%s, %s)",
                            skill.getSkillName(),
                            skill.getCategory() != null ? skill.getCategory() : "N/A",
                            skill.getProficiency() != null ? skill.getProficiency() : "N/A"));
                }
            }
        } catch (ApiException e) {
            display.printLine("    (failed to load skills: " + e.getMessage() + ")");
        }

        display.printLine("");
        display.prompt("Press Enter to go back...", context.getScanner());
        context.setState(new ResourceDashboardScreen());
    }

    private void pause() {
        try { Thread.sleep(1200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

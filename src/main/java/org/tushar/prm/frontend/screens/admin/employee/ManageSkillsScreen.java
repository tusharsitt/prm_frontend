package org.tushar.prm.frontend.screens.admin.employee;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.api.EmployeeClient;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.employee.EmployeeSkillResponse;

import java.util.List;


public class ManageSkillsScreen implements ScreenState {

    private static final String SEPARATOR = "  ──────────────────────────────────────────────";

    private final Integer preloadedEmployeeId;

    /** Entry from menu — shows the employee ID prompt. */
    public ManageSkillsScreen() {
        this.preloadedEmployeeId = null;
    }

    /** Re-entry after a sub-operation — skips the prompt and shows the same employee. */
    public ManageSkillsScreen(int employeeId) {
        this.preloadedEmployeeId = employeeId;
    }

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("MANAGE SKILLS");

        final int employeeId = resolveEmployeeId(context);
        if (employeeId < 0) {
            return; // user entered 'B' or invalid — re-render or navigate handled inside
        }

        final List<EmployeeSkillResponse> skills = fetchSkills(employeeId, context);
        if (skills == null) {
            return; // error displayed; re-render or navigate handled inside
        }

        displaySkills(employeeId, skills, display);

        display.printLine("");
        display.printLine("  1. Add Skill");
        display.printLine("  2. Back");
        display.printLine("");

        final String option = display.prompt("Enter option: ", context.getScanner());
        switch (option.trim()) {
            case "1" -> context.setState(new AddEmployeeSkillScreen(employeeId));
            case "2" -> context.setState(new ManageEmployeesMenu());
            default  -> {
                display.printError("Invalid option.");
                pause();
                context.setState(new ManageSkillsScreen(employeeId));
            }
        }
    }

    // -------------------------------------------------------------------------
    // Private helpers
    // -------------------------------------------------------------------------

    /**
     * Returns the employee ID to use, or {@code -1} if navigation should be
     * deferred (invalid input re-renders, 'B' goes back).
     */
    private int resolveEmployeeId(ApplicationContext context) {
        if (preloadedEmployeeId != null) {
            return preloadedEmployeeId;
        }

        final DisplayHandler display = context.getDisplay();
        display.printLine("");
        final String input = display.prompt("Enter Employee ID (or B to go back): ", context.getScanner());

        if ("B".equalsIgnoreCase(input.trim())) {
            context.setState(new ManageEmployeesMenu());
            return -1;
        }

        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            display.printError("Invalid ID — please enter a number.");
            pause();
            return -1; // re-render (no setState → same screen loops)
        }
    }

    private List<EmployeeSkillResponse> fetchSkills(int employeeId, ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        final EmployeeClient client = context.getApiFactory().getEmployeeClient();
        try {
            return client.getEmployeeSkills(employeeId);
        } catch (ApiException e) {
            display.printError("Could not load skills for employee #" + employeeId + ": " + e.getMessage());
            pause();
            context.setState(new ManageEmployeesMenu());
            return null;
        }
    }

    private void displaySkills(int employeeId, List<EmployeeSkillResponse> skills, DisplayHandler display) {
        display.printLine("");
        display.printLine("  Employee #" + employeeId + " — Current Skills:");
        display.printLine(SEPARATOR);

        if (skills.isEmpty()) {
            display.printLine("    (no skills assigned yet)");
        } else {
            for (int i = 0; i < skills.size(); i++) {
                final EmployeeSkillResponse s = skills.get(i);
                display.printLine(String.format("  %2d. %-22s %-10s %s",
                        i + 1,
                        s.getSkillName(),
                        s.getCategory() != null ? s.getCategory().name() : "",
                        s.getProficiency() != null ? s.getProficiency().name() : ""));
            }
        }

        display.printLine(SEPARATOR);
    }

    private void pause() {
        try { Thread.sleep(1000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

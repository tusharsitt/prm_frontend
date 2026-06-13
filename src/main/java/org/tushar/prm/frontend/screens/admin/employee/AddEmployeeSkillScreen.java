package org.tushar.prm.frontend.screens.admin.employee;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.api.EmployeeClient;
import org.tushar.prm.frontend.api.SkillClient;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.employee.AddEmployeeSkillRequest;
import org.tushar.prm.frontend.dto.employee.enums.Proficiency;
import org.tushar.prm.frontend.dto.skill.SkillResponse;

import java.util.List;


public class AddEmployeeSkillScreen implements ScreenState {

    private static final Proficiency[] PROFICIENCY_VALUES = Proficiency.values();
    private static final String SEPARATOR = "  ──────────────────────────────────────────────";

    private final int employeeId;

    public AddEmployeeSkillScreen(int employeeId) {
        this.employeeId = employeeId;
    }

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("ADD SKILL — Employee #" + employeeId);

        final List<SkillResponse> skills = fetchAllSkills(context);
        if (skills == null) {
            return; // error handled; navigated away
        }

        if (skills.isEmpty()) {
            display.printLine("");
            display.printLine("  No skills exist in the system yet. Please seed the database first.");
            display.printLine("");
            display.prompt("Press Enter to go back...", context.getScanner());
            context.setState(new ManageSkillsScreen(employeeId));
            return;
        }

        final SkillResponse selectedSkill = promptSkillSelection(skills, context);
        if (selectedSkill == null) {
            return; // user chose to go back
        }

        final Proficiency selectedProficiency = promptProficiency(context);
        if (selectedProficiency == null) {
            return; // user chose to go back
        }

        addSkill(selectedSkill, selectedProficiency, context);
    }

   
    private List<SkillResponse> fetchAllSkills(ApplicationContext context) {
        final SkillClient client = context.getApiFactory().getSkillClient();
        final DisplayHandler display = context.getDisplay();
        try {
            return client.getAllSkills();
        } catch (ApiException e) {
            display.printError("Could not load skills catalogue: " + e.getMessage());
            pause();
            context.setState(new ManageSkillsScreen(employeeId));
            return null;
        }
    }

    private SkillResponse promptSkillSelection(List<SkillResponse> skills, ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.printLine("");
        display.printLine("  Available Skills:");
        display.printLine(SEPARATOR);

        for (int i = 0; i < skills.size(); i++) {
            final SkillResponse s = skills.get(i);
            display.printLine(String.format("  %3d. %-25s [%s]",
                    i + 1,
                    s.getName(),
                    s.getCategory() != null ? s.getCategory().name() : "UNKNOWN"));
        }

        display.printLine(SEPARATOR);
        display.printLine(String.format("  %3d. Back (cancel)", skills.size() + 1));
        display.printLine("");

        final String input = display.prompt("Select skill (enter number): ", context.getScanner());

        final int index;
        try {
            index = Integer.parseInt(input.trim()) - 1;
        } catch (NumberFormatException e) {
            display.printError("Invalid input — please enter a number.");
            pause();
            context.setState(new ManageSkillsScreen(employeeId));
            return null;
        }

        if (index == skills.size()) {
            // "Back" option
            context.setState(new ManageSkillsScreen(employeeId));
            return null;
        }

        if (index < 0 || index >= skills.size()) {
            display.printError("Choice out of range.");
            pause();
            context.setState(new ManageSkillsScreen(employeeId));
            return null;
        }

        return skills.get(index);
    }

    private Proficiency promptProficiency(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();

        display.printLine("");
        display.printLine("  Select Proficiency Level:");
        display.printLine(SEPARATOR);

        for (int i = 0; i < PROFICIENCY_VALUES.length; i++) {
            display.printLine(String.format("  %d. %s", i + 1, PROFICIENCY_VALUES[i].name()));
        }
        display.printLine(String.format("  %d. Back (cancel)", PROFICIENCY_VALUES.length + 1));
        display.printLine("");

        final String input = display.prompt("Enter choice: ", context.getScanner());

        final int index;
        try {
            index = Integer.parseInt(input.trim()) - 1;
        } catch (NumberFormatException e) {
            display.printError("Invalid input — please enter a number.");
            pause();
            context.setState(new ManageSkillsScreen(employeeId));
            return null;
        }

        if (index == PROFICIENCY_VALUES.length) {
            context.setState(new ManageSkillsScreen(employeeId));
            return null;
        }

        if (index < 0 || index >= PROFICIENCY_VALUES.length) {
            display.printError("Choice out of range.");
            pause();
            context.setState(new ManageSkillsScreen(employeeId));
            return null;
        }

        return PROFICIENCY_VALUES[index];
    }

    private void addSkill(SkillResponse skill, Proficiency proficiency, ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        final EmployeeClient client = context.getApiFactory().getEmployeeClient();

        final AddEmployeeSkillRequest request = new AddEmployeeSkillRequest(
                skill.getName(),
                skill.getCategory() != null ? skill.getCategory().name() : "",
                proficiency.name()
        );

        display.printLine("");
        try {
            client.addEmployeeSkill(employeeId, request);
            display.printSuccess("Skill \"" + skill.getName() + "\" added at " + proficiency.name() + " level. ✓");
        } catch (ApiException e) {
            display.printError("Failed to add skill: " + e.getMessage());
        }

        pause();
        context.setState(new ManageSkillsScreen(employeeId));
    }

    private void pause() {
        try { Thread.sleep(1200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

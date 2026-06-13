package org.tushar.prm.frontend.screens.admin.employee;

import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.screens.admin.AdminMenuScreen;

import java.util.List;

/**
 * Screen 3.1 — Manage Employees sub-menu.
 *
 * <p>Routes to all five employee management screens.
 * Navigates back to {@link AdminMenuScreen} on option 6.
 */
public class ManageEmployeesMenu implements ScreenState {

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("MANAGE EMPLOYEES");

        display.printMenu(List.of(
                "View All Employees",
                "Update Employee",
                "Deactivate Employee",
                "Manage Employee Skills",
                "Assign Manager",
                "Back"
        ));

        final String option = display.prompt("Enter option: ", context.getScanner());
        routeOption(option, context);
    }

    private void routeOption(String option, ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        switch (option.trim()) {
            case "1" -> context.setState(new ViewAllEmployeesScreen());
            case "2" -> context.setState(new UpdateEmployeeScreen());
            case "3" -> context.setState(new DeactivateEmployeeScreen());
            case "4" -> context.setState(new ManageSkillsScreen());
            case "5" -> context.setState(new AssignManagerScreen());
            case "6" -> context.setState(new AdminMenuScreen());
            default -> {
                display.printError("Invalid option. Please enter 1–6.");
                pause();
            }
        }
    }

    private void pause() {
        try { Thread.sleep(800); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

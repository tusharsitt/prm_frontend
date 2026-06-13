package org.tushar.prm.frontend.screens.employee;

import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.screens.auth.StartScreen;

import java.util.List;

public class EmployeeMenuScreen implements ScreenState {

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("EMPLOYEE MENU", "Welcome, " + context.getUserSession().getFullName());

        display.printMenu(List.of(
                "Submit Timesheet",
                "View My Timesheets",
                "View My Allocations",
                "Logout"
        ));

        final String option = display.prompt("Enter option: ", context.getScanner());
        routeOption(option, context);
    }

    private void routeOption(String option, ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        switch (option.trim()) {
            case "1" -> context.setState(new SubmitTimesheetScreen());
            case "2" -> context.setState(new ViewMyTimesheetsScreen());
            case "3" -> context.setState(new ViewMyAllocationsScreen());
            case "4" -> {
                context.getUserSession().clear();
                context.setState(new StartScreen());
            }
            default -> {
                display.printError("Invalid option. Please enter 1–4.");
                pause();
            }
        }
    }

    private void pause() {
        try { Thread.sleep(800); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

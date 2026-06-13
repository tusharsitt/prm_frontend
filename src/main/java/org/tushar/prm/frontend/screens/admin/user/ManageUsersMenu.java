package org.tushar.prm.frontend.screens.admin.user;

import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.screens.admin.AdminMenuScreen;

import java.util.List;

public class ManageUsersMenu implements ScreenState {

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("MANAGE USERS");

        display.printMenu(List.of(
                "Create User Account",
                "View All Users",
                "Reset User Password",
                "Deactivate User",
                "Back"
        ));

        final String option = display.prompt("Enter option: ", context.getScanner());
        routeOption(option, context);
    }

    private void routeOption(String option, ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        switch (option.trim()) {
            case "1" -> context.setState(new CreateUserScreen());
            case "2" -> context.setState(new ViewAllUsersScreen());
            case "3" -> context.setState(new ResetUserPasswordScreen());
            case "4" -> context.setState(new DeactivateUserScreen());
            case "5" -> context.setState(new AdminMenuScreen());
            default -> {
                display.printError("Invalid option. Please enter 1–5.");
                pause();
            }
        }
    }

    private void pause() {
        try { Thread.sleep(800); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

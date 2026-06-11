package org.tushar.prm.frontend.screens.auth;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.auth.LoginRequest;
import org.tushar.prm.frontend.screens.admin.AdminMenuScreen;
import org.tushar.prm.frontend.screens.employee.EmployeeMenuScreen;
import org.tushar.prm.frontend.screens.manager.ManagerMenuScreen;

import java.util.List;

/**
 * Screen 1 — Application Start / Login.
 *
 * <p>Entry point of the application. Presents the main menu with Login and Exit options.
 * On successful login, routes to the appropriate role menu or to
 * {@link ChangePasswordScreen} if the account requires a password reset.
 *
 * <p>BRD reference: Section 4.2, Screen 1.
 */
public class StartScreen implements ScreenState {

    private static final String ROLE_ADMIN    = "ADMIN";
    private static final String ROLE_MANAGER  = "MANAGER";
    private static final String ROLE_EMPLOYEE = "EMPLOYEE";

    private static final int PAUSE_MS = 1500;

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();

        display.clearScreen();
        display.printHeader("PROJECT & RESOURCE MANAGEMENT TOOL", "Learn & Code — Final Project");
        display.printMenu(List.of("Login", "Exit"));

        final String option = display.prompt("Enter option: ", context.getScanner());

        switch (option) {
            case "1" -> handleLogin(context);
            case "2" -> handleExit(context);
            default  -> {
                display.printError("Invalid option. Please enter 1 or 2.");
                pause();
            }
        }
    }

    // -------------------------------------------------------------------------
    // Private helpers
    // -------------------------------------------------------------------------

    private void handleLogin(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();

        display.printLine();
        final String username = display.prompt("Username : ", context.getScanner());
        final String password = display.promptPassword("Password : ", context.getScanner());
        display.printLine();

        try {
            context.getApiFactory().getAuthClient().login(new LoginRequest(username, password));
            routeAfterLogin(context);
        } catch (ApiException e) {
            display.printError("Login failed: " + e.getMessage());
            pause();
        }
    }

    /**
     * Routes to the change-password screen or the role-appropriate menu
     * based on the session state after a successful login.
     */
    private void routeAfterLogin(ApplicationContext context) {
        if (context.getUserSession().isForcePasswordChange()) {
            context.setState(new ChangePasswordScreen());
            return;
        }
        navigateToRoleMenu(context);
    }

    /**
     * Transitions to the menu screen matching the user's role.
     * Displays an error and stays on this screen for unknown roles.
     */
    private void navigateToRoleMenu(ApplicationContext context) {
        final String role = context.getUserSession().getRole();
        switch (role) {
            case ROLE_ADMIN    -> context.setState(new AdminMenuScreen());
            case ROLE_MANAGER  -> context.setState(new ManagerMenuScreen());
            case ROLE_EMPLOYEE -> context.setState(new EmployeeMenuScreen());
            default -> {
                context.getDisplay().printError(
                        "Unrecognised role '" + role + "'. Please contact your administrator.");
                pause();
            }
        }
    }

    private void handleExit(ApplicationContext context) {
        context.getDisplay().printLine("Goodbye!");
        context.setState(null);
    }

    private void pause() {
        try {
            Thread.sleep(PAUSE_MS);
        } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
        }
    }
}

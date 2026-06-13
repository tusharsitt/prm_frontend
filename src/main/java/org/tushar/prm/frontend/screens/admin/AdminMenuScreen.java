package org.tushar.prm.frontend.screens.admin;

import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.screens.admin.employee.ManageEmployeesMenu;
import org.tushar.prm.frontend.screens.auth.StartScreen;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Screen 3 — Admin Main Menu.
 *
 * <p>Entry point for all admin operations after a successful login.
 * Routes to sub-menus. Options 2–5 display a "coming soon" notice
 * and re-render this screen automatically.
 */
public class AdminMenuScreen implements ScreenState {

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd-MM-yyyy  HH:mm");

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();

        final String subtitle = "Welcome, " + context.getUserSession().getFullName()
                + "  |  " + LocalDateTime.now().format(DATE_FMT);
        display.printHeader("ADMIN PANEL", subtitle);

        display.printMenu(List.of(
                "Manage Employees",
                "Manage Projects",
                "View All Allocations",
                "Manage Users",
                "System Configuration",
                "Logout"
        ));

        final String option = display.prompt("Enter option: ", context.getScanner());
        routeOption(option, context);
    }

    // -------------------------------------------------------------------------
    // Private helpers
    // -------------------------------------------------------------------------

    private void routeOption(String option, ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        switch (option.trim()) {
            case "1" -> context.setState(new ManageEmployeesMenu());
            case "2" -> context.setState(new org.tushar.prm.frontend.screens.admin.project.ManageProjectsMenu());
            case "3" -> context.setState(new org.tushar.prm.frontend.screens.admin.allocation.ViewAllAllocationsScreen());
            case "4" -> context.setState(new org.tushar.prm.frontend.screens.admin.user.ManageUsersMenu());
            case "5" -> context.setState(new org.tushar.prm.frontend.screens.admin.system.ManageSystemConfigScreen());
            case "6" -> logout(context);
            default -> {
                display.printError("Invalid option. Please enter 1–6.");
                pause();
            }
        }
    }

    private void showComingSoon(DisplayHandler display, java.util.Scanner scanner) {
        display.printLine("");
        display.printLine("  [ This feature is coming soon. ]");
        display.printLine("");
        display.prompt("Press Enter to return...", scanner);
        // No setState → same screen re-renders on next loop iteration
    }

    private void logout(ApplicationContext context) {
        context.getUserSession().clear();
        context.setState(new StartScreen());
    }

    private void pause() {
        try { Thread.sleep(1000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

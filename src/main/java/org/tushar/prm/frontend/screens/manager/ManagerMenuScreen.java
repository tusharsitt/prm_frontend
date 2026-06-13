package org.tushar.prm.frontend.screens.manager;

import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.screens.auth.StartScreen;

import java.util.List;

public class ManagerMenuScreen implements ScreenState {

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("MANAGER MENU", "Welcome, " + context.getUserSession().getFullName());

        display.printMenu(List.of(
                "Resource Dashboard",
                "Allocate Resource",
                "My Projects",
                "Timesheets",
                "AI Assistant",
                "Logout"
        ));

        final String option = display.prompt("Enter option: ", context.getScanner());
        routeOption(option, context);
    }

    private void routeOption(String option, ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        switch (option.trim()) {
            case "1" -> context.setState(new ResourceDashboardScreen());
            case "2" -> context.setState(new AllocateResourceMenu());
            case "3" -> context.setState(new MyProjectsScreen());
            case "4" -> context.setState(new ManagerTimesheetsScreen());
            case "5" -> context.setState(new AiAssistantScreen());
            case "6" -> {
                context.getUserSession().clear();
                context.setState(new StartScreen());
            }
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

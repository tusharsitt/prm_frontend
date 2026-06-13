package org.tushar.prm.frontend.screens.manager;

import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;

import java.util.List;

public class AllocateResourceMenu implements ScreenState {

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("ALLOCATE RESOURCE");

        display.printMenu(List.of(
                "Find resource using AI (recommended)",
                "Allocate directly (I already know who I want)",
                "End an existing allocation",
                "Back"
        ));

        final String option = display.prompt("Enter option: ", context.getScanner());
        switch (option.trim()) {
            case "1" -> context.setState(new SkillMatchScreen());
            case "2" -> context.setState(new DirectAllocationScreen());
            case "3" -> context.setState(new EndAllocationScreen());
            case "4" -> context.setState(new ManagerMenuScreen());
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

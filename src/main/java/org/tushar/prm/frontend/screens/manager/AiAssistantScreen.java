package org.tushar.prm.frontend.screens.manager;

import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;

import java.util.List;

public class AiAssistantScreen implements ScreenState {

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("AI ASSISTANT");

        display.printMenu(List.of(
                "Skill Match    — Find best employees for a project requirement",
                "Risk Summary   — Get a health analysis for a project",
                "Back"
        ));

        final String option = display.prompt("Enter option: ", context.getScanner());
        switch (option.trim()) {
            case "1" -> context.setState(new SkillMatchScreen());
            case "2" -> {
                String projectIdInput = display.prompt("Enter Project ID: ", context.getScanner());
                try {
                    int pId = Integer.parseInt(projectIdInput.trim());
                    context.setState(new AiRiskSummaryScreen(pId));
                } catch (NumberFormatException e) {
                    display.printError("Invalid Project ID.");
                    context.getScanner().nextLine();
                    context.setState(new AiAssistantScreen());
                }
            }
            case "3" -> context.setState(new ManagerMenuScreen());
            default -> {
                display.printError("Invalid option.");
                context.getScanner().nextLine();
                context.setState(new AiAssistantScreen());
            }
        }
    }
}

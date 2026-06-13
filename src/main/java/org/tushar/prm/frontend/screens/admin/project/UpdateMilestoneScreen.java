package org.tushar.prm.frontend.screens.admin.project;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.api.MilestoneClient;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.project.UpdateMilestoneRequest;
import org.tushar.prm.frontend.dto.project.enums.MilestoneStatus;

public class UpdateMilestoneScreen implements ScreenState {

    private static final MilestoneStatus[] STATUS_VALUES = MilestoneStatus.values();
    private final int projectId;

    public UpdateMilestoneScreen(int projectId) {
        this.projectId = projectId;
    }

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("UPDATE MILESTONE");

        final String idInput = display.prompt("Enter Milestone ID (or B to go back): ", context.getScanner());
        if ("B".equalsIgnoreCase(idInput.trim())) {
            context.setState(new ManageMilestonesScreen(projectId));
            return;
        }

        final int milestoneId;
        try {
            milestoneId = Integer.parseInt(idInput.trim());
        } catch (NumberFormatException e) {
            display.printError("Invalid Milestone ID.");
            pause();
            return;
        }

        display.printLine("");
        display.printLine("Enter new details:");

        final String name = display.prompt("Milestone Name: ", context.getScanner());
        if (name.isBlank()) {
            display.printError("Name cannot be blank.");
            pause();
            return;
        }

        final String dueDate = display.prompt("Due Date (YYYY-MM-DD): ", context.getScanner());
        
        final String spInput = display.prompt("Story Points: ", context.getScanner());
        final int storyPoints;
        try {
            storyPoints = Integer.parseInt(spInput.trim());
        } catch (NumberFormatException e) {
            display.printError("Invalid Story Points. Must be a number.");
            pause();
            return;
        }

        final MilestoneStatus status = promptStatus(context);
        if (status == null) return;

        final UpdateMilestoneRequest request = new UpdateMilestoneRequest(
                name.trim(), dueDate.trim(), storyPoints, status);

        updateMilestone(milestoneId, request, context);
    }

    private MilestoneStatus promptStatus(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.printLine("");
        display.printLine("  Select Status:");
        for (int i = 0; i < STATUS_VALUES.length; i++) {
            display.printLine(String.format("  %d. %s", i + 1, STATUS_VALUES[i].name()));
        }
        
        final String input = display.prompt("Choice: ", context.getScanner());
        try {
            int index = Integer.parseInt(input.trim()) - 1;
            if (index >= 0 && index < STATUS_VALUES.length) {
                return STATUS_VALUES[index];
            }
        } catch (NumberFormatException ignored) {}

        display.printError("Invalid status choice.");
        pause();
        return null;
    }

    private void updateMilestone(int milestoneId, UpdateMilestoneRequest request, ApplicationContext context) {
        final MilestoneClient client = context.getApiFactory().getMilestoneClient();
        final DisplayHandler display = context.getDisplay();

        try {
            client.updateMilestone(milestoneId, request);
            display.printSuccess("Milestone updated successfully.");
        } catch (ApiException e) {
            display.printError("Failed to update milestone: " + e.getMessage());
        }

        pause();
        context.setState(new ManageMilestonesScreen(projectId));
    }

    private void pause() {
        try { Thread.sleep(1200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

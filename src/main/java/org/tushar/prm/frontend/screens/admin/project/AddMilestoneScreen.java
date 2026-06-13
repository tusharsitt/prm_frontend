package org.tushar.prm.frontend.screens.admin.project;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.api.ProjectClient;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.project.CreateMilestoneRequest;

public class AddMilestoneScreen implements ScreenState {

    private final int projectId;

    public AddMilestoneScreen(int projectId) {
        this.projectId = projectId;
    }

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("ADD MILESTONE — Project #" + projectId);

        final String name = display.prompt("Milestone Name (or B to go back): ", context.getScanner());
        if (name.isBlank() || "B".equalsIgnoreCase(name.trim())) {
            context.setState(new ManageMilestonesScreen(projectId));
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

        final CreateMilestoneRequest request = new CreateMilestoneRequest(name.trim(), dueDate.trim(), storyPoints);
        addMilestone(request, context);
    }

    private void addMilestone(CreateMilestoneRequest request, ApplicationContext context) {
        final ProjectClient client = context.getApiFactory().getProjectClient();
        final DisplayHandler display = context.getDisplay();

        try {
            client.addMilestone(projectId, request);
            display.printSuccess("Milestone added successfully.");
        } catch (ApiException e) {
            display.printError("Failed to add milestone: " + e.getMessage());
        }

        pause();
        context.setState(new ManageMilestonesScreen(projectId));
    }

    private void pause() {
        try { Thread.sleep(1200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

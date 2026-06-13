package org.tushar.prm.frontend.screens.admin.project;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.api.ProjectClient;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.project.CreateProjectRequest;
import org.tushar.prm.frontend.dto.project.enums.ProjectStatus;

public class CreateProjectScreen implements ScreenState {

    private static final ProjectStatus[] STATUS_VALUES = ProjectStatus.values();

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("CREATE PROJECT");

        final String name = display.prompt("Project Name: ", context.getScanner());
        if (name.isBlank() || "B".equalsIgnoreCase(name.trim())) {
            context.setState(new ManageProjectsMenu());
            return;
        }

        final String description = display.prompt("Description: ", context.getScanner());
        final String startDate = display.prompt("Start Date (YYYY-MM-DD): ", context.getScanner());
        final String endDate = display.prompt("End Date (YYYY-MM-DD): ", context.getScanner());
        
        final ProjectStatus status = promptStatus(context);
        if (status == null) return; // User chose back or error

        final String managerInput = display.prompt("Manager User ID: ", context.getScanner());
        final int managerId;
        try {
            managerId = Integer.parseInt(managerInput.trim());
        } catch (NumberFormatException e) {
            display.printError("Invalid Manager ID. Must be a number.");
            pause();
            return; // re-render
        }

        final CreateProjectRequest request = new CreateProjectRequest(
                name.trim(), description.trim(), startDate.trim(), endDate.trim(), status, managerId);

        createProject(request, context);
    }

    private ProjectStatus promptStatus(ApplicationContext context) {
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

    private void createProject(CreateProjectRequest request, ApplicationContext context) {
        final ProjectClient client = context.getApiFactory().getProjectClient();
        final DisplayHandler display = context.getDisplay();

        try {
            client.createProject(request);
            display.printSuccess("Project created successfully.");
            display.prompt("Press Enter to continue...", context.getScanner());
            context.setState(new ManageProjectsMenu());
        } catch (ApiException e) {
            display.printError("Failed to create project: " + e.getMessage());
            pause();
            // stay on screen to retry (loop)
        }
    }

    private void pause() {
        try { Thread.sleep(1200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

package org.tushar.prm.frontend.screens.admin.project;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.api.ProjectClient;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.project.ProjectResponse;
import org.tushar.prm.frontend.dto.project.enums.ProjectHealth;
import org.tushar.prm.frontend.dto.project.enums.ProjectStatus;

import java.util.List;

public class ViewAllProjectsScreen implements ScreenState {

    private static final String ROW_FORMAT = "%-6s %-25s %-12s %-12s %-12s";
    private static final String SEPARATOR = "──────────────────────────────────────────────────────────────────────────";

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("ALL PROJECTS");

        final ProjectClient client = context.getApiFactory().getProjectClient();
        final List<ProjectResponse> projects;

        try {
            projects = client.getAllProjects();
        } catch (ApiException e) {
            display.printError("Failed to load projects: " + e.getMessage());
            pause();
            context.setState(new ManageProjectsMenu());
            return;
        }

        displayTable(projects, display);
        display.printLine("");
        display.printLine("  [B] Back");
        display.printLine("");

        final String input = display.prompt("Enter option: ", context.getScanner());
        if ("B".equalsIgnoreCase(input.trim())) {
            context.setState(new ManageProjectsMenu());
        }
    }

    private void displayTable(List<ProjectResponse> projects, DisplayHandler display) {
        display.printLine(String.format(ROW_FORMAT, "ID", "Name", "Status", "Health", "Manager ID"));
        display.printLine(SEPARATOR);

        for (ProjectResponse proj : projects) {
            display.printLine(String.format(ROW_FORMAT,
                    proj.getId(),
                    truncate(proj.getName(), 25),
                    formatStatus(proj.getStatus()),
                    formatHealth(proj.getHealth()),
                    proj.getManagerId() != null ? proj.getManagerId().toString() : "N/A"
            ));
        }
        display.printLine(SEPARATOR);
        display.printLine("Total Projects: " + projects.size());
    }

    private String formatStatus(ProjectStatus status) {
        return status != null ? status.name() : "N/A";
    }

    private String formatHealth(ProjectHealth health) {
        return health != null ? health.name() : "N/A";
    }

    private String truncate(String value, int maxLen) {
        if (value == null) return "";
        return value.length() <= maxLen ? value : value.substring(0, maxLen - 1) + "…";
    }

    private void pause() {
        try { Thread.sleep(1200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

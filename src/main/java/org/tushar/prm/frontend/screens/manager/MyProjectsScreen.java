package org.tushar.prm.frontend.screens.manager;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.api.ManagerClient;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.project.ProjectResponse;

import java.util.List;

public class MyProjectsScreen implements ScreenState {

    private static final String SEPARATOR = "  ──────────────────────────────────────────────────────";

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("MY PROJECTS");

        final ManagerClient client = context.getApiFactory().getManagerClient();
        final List<ProjectResponse> projects;
        try {
            projects = client.getMyProjects();
        } catch (ApiException e) {
            display.printError("Failed to load projects: " + e.getMessage());
            pause();
            context.setState(new ManagerMenuScreen());
            return;
        }

        if (projects.isEmpty()) {
            display.printLine("  No projects found.");
            display.prompt("Press Enter to go back...", context.getScanner());
            context.setState(new ManagerMenuScreen());
            return;
        }

        display.printLine(String.format("  %-4s %-24s %-14s %-12s", "#", "Project", "End Date", "Health"));
        display.printLine(SEPARATOR);
        for (int i = 0; i < projects.size(); i++) {
            final ProjectResponse p = projects.get(i);
            display.printLine(String.format("  %-4d %-24s %-14s %-12s",
                    i + 1,
                    truncate(p.getName(), 24),
                    p.getEndDate() != null ? p.getEndDate() : "N/A",
                    p.getHealth() != null ? p.getHealth().name() : "N/A"
            ));
        }
        display.printLine(SEPARATOR);

        display.printLine("");
        display.printLine("  [#] Select project to view details     [B] Back");
        display.printLine("");

        final String input = display.prompt("Enter option: ", context.getScanner());
        if ("B".equalsIgnoreCase(input.trim())) {
            context.setState(new ManagerMenuScreen());
            return;
        }

        try {
            int index = Integer.parseInt(input.trim()) - 1;
            if (index >= 0 && index < projects.size()) {
                context.setState(new ProjectDetailScreen(projects.get(index).getId()));
            } else {
                display.printError("Invalid selection.");
                pause();
                context.setState(new MyProjectsScreen());
            }
        } catch (NumberFormatException e) {
            display.printError("Invalid input.");
            pause();
            context.setState(new MyProjectsScreen());
        }
    }

    private String truncate(String value, int maxLen) {
        if (value == null) return "";
        return value.length() <= maxLen ? value : value.substring(0, maxLen - 1) + "…";
    }

    private void pause() {
        try { Thread.sleep(1200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

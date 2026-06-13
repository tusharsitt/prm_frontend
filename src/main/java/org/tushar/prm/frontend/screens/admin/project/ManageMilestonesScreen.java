package org.tushar.prm.frontend.screens.admin.project;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.api.ProjectClient;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.project.MilestoneResponse;

import java.util.List;

public class ManageMilestonesScreen implements ScreenState {

    private static final String SEPARATOR = "  ───────────────────────────────────────────────────────────────────";
    private final Integer preloadedProjectId;

    public ManageMilestonesScreen() {
        this.preloadedProjectId = null;
    }

    public ManageMilestonesScreen(int projectId) {
        this.preloadedProjectId = projectId;
    }

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("MANAGE MILESTONES");

        final int projectId = resolveProjectId(context);
        if (projectId < 0) return;

        final List<MilestoneResponse> milestones = fetchMilestones(projectId, context);
        if (milestones == null) return;

        displayMilestones(projectId, milestones, display);

        display.printLine("");
        display.printLine("  1. Add Milestone");
        display.printLine("  2. Update Milestone");
        display.printLine("  3. Back");
        display.printLine("");

        final String option = display.prompt("Enter option: ", context.getScanner());
        switch (option.trim()) {
            case "1" -> context.setState(new AddMilestoneScreen(projectId));
            case "2" -> context.setState(new UpdateMilestoneScreen(projectId));
            case "3" -> context.setState(new ManageProjectsMenu());
            default -> {
                display.printError("Invalid option.");
                pause();
                context.setState(new ManageMilestonesScreen(projectId));
            }
        }
    }

    private int resolveProjectId(ApplicationContext context) {
        if (preloadedProjectId != null) return preloadedProjectId;

        final DisplayHandler display = context.getDisplay();
        display.printLine("");
        final String input = display.prompt("Enter Project ID (or B to go back): ", context.getScanner());

        if ("B".equalsIgnoreCase(input.trim())) {
            context.setState(new ManageProjectsMenu());
            return -1;
        }

        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            display.printError("Invalid ID — please enter a number.");
            pause();
            return -1;
        }
    }

    private List<MilestoneResponse> fetchMilestones(int projectId, ApplicationContext context) {
        final ProjectClient client = context.getApiFactory().getProjectClient();
        final DisplayHandler display = context.getDisplay();
        try {
            return client.getMilestonesForProject(projectId);
        } catch (ApiException e) {
            display.printError("Failed to load milestones: " + e.getMessage());
            pause();
            context.setState(new ManageProjectsMenu());
            return null;
        }
    }

    private void displayMilestones(int projectId, List<MilestoneResponse> milestones, DisplayHandler display) {
        display.printLine("");
        display.printLine("  Project #" + projectId + " Milestones:");
        display.printLine(SEPARATOR);

        if (milestones.isEmpty()) {
            display.printLine("    (no milestones)");
        } else {
            for (MilestoneResponse m : milestones) {
                display.printLine(String.format("  ID: %-4d | %-20s | Due: %-10s | SP: %-4d | %s",
                        m.getId(),
                        truncate(m.getName(), 20),
                        m.getDueDate() != null ? m.getDueDate() : "N/A",
                        m.getStoryPoint() != null ? m.getStoryPoint() : 0,
                        m.getStatus() != null ? m.getStatus().name() : "N/A"));
            }
        }
        display.printLine(SEPARATOR);
    }

    private String truncate(String value, int maxLen) {
        if (value == null) return "";
        return value.length() <= maxLen ? value : value.substring(0, maxLen - 1) + "…";
    }

    private void pause() {
        try { Thread.sleep(1200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

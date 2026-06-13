package org.tushar.prm.frontend.screens.manager;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.api.ProjectClient;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.project.MilestoneResponse;
import org.tushar.prm.frontend.dto.project.ProjectResponse;
import org.tushar.prm.frontend.dto.timesheet.AllocationResponse;

import java.util.List;

public class ProjectDetailScreen implements ScreenState {

    private static final String SEPARATOR = "  ──────────────────────────────────────────────────────────────";
    private final int projectId;

    public ProjectDetailScreen(int projectId) {
        this.projectId = projectId;
    }

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();

        final ProjectClient client = context.getApiFactory().getProjectClient();

        // Load project
        final ProjectResponse project;
        try {
            project = client.getProjectById(projectId);
        } catch (ApiException e) {
            display.printError("Failed to load project: " + e.getMessage());
            pause();
            context.setState(new MyProjectsScreen());
            return;
        }

        display.printHeader("── " + project.getName() + " ──────────────────────────────");
        display.printLine(String.format("  Status         : %s", project.getStatus() != null ? project.getStatus().name() : "N/A"));
        display.printLine(String.format("  Health         : %s", project.getHealth() != null ? project.getHealth().name() : "N/A"));
        display.printLine(String.format("  End Date       : %s", project.getEndDate() != null ? project.getEndDate() : "N/A"));
        display.printLine(String.format("  Description    : %s", truncate(project.getDescription(), 60)));

        // Milestones
        display.printLine("");
        display.printLine("  Milestones:");
        display.printLine(String.format("  %-4s %-26s %-14s %-14s", "#", "Title", "Due Date", "Status"));
        display.printLine(SEPARATOR);
        try {
            final List<MilestoneResponse> milestones = client.getMilestonesForProject(projectId);
            for (int i = 0; i < milestones.size(); i++) {
                final MilestoneResponse m = milestones.get(i);
                display.printLine(String.format("  %-4d %-26s %-14s %-14s",
                        i + 1,
                        truncate(m.getName(), 26),
                        m.getDueDate() != null ? m.getDueDate() : "N/A",
                        m.getStatus() != null ? m.getStatus().name() : "N/A"
                ));
            }
        } catch (ApiException e) {
            display.printLine("  (failed to load milestones: " + e.getMessage() + ")");
        }
        display.printLine(SEPARATOR);

        // Allocated Resources
        display.printLine("");
        display.printLine("  Allocated Resources:");
        display.printLine(String.format("  %-22s %-6s %-14s %-14s", "Name", "%", "From", "To"));
        display.printLine(SEPARATOR);
        try {
            final List<AllocationResponse> allocations = client.getAllocationsForProject(projectId);
            for (AllocationResponse a : allocations) {
                display.printLine(String.format("  %-22s %-6d %-14s %-14s",
                        truncate(a.getEmployeeName(), 22),
                        a.getBandwidthPercentage() != null ? a.getBandwidthPercentage() : 0,
                        a.getFromDate() != null ? a.getFromDate() : "N/A",
                        a.getToDate() != null ? a.getToDate() : "Open"
                ));
            }
        } catch (ApiException e) {
            display.printLine("  (failed to load allocations: " + e.getMessage() + ")");
        }
        display.printLine(SEPARATOR);

        display.printLine("");
        display.printLine("  [A] Get AI Risk Summary     [B] Back");
        display.printLine("");

        final String input = display.prompt("Enter option: ", context.getScanner());
        if ("A".equalsIgnoreCase(input.trim())) {
            context.setState(new AiRiskSummaryScreen(projectId));
        } else if ("B".equalsIgnoreCase(input.trim())) {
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

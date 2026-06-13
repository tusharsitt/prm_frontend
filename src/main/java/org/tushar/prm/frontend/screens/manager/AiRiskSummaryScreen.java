package org.tushar.prm.frontend.screens.manager;

import org.tushar.prm.frontend.api.AiClient;
import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.ai.RiskSummaryResponse;

public class AiRiskSummaryScreen implements ScreenState {

    private final int projectId;

    public AiRiskSummaryScreen(int projectId) {
        this.projectId = projectId;
    }

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("AI RISK SUMMARY");

        display.printLine("Loading AI analysis for Project ID: " + projectId + "...");

        final AiClient aiClient = context.getApiFactory().getAiClient();
        final RiskSummaryResponse response;
        try {
            response = aiClient.getRiskSummary(projectId);
        } catch (ApiException e) {
            display.printError("Failed to generate risk summary: " + e.getMessage());
            display.prompt("Press Enter to go back...", context.getScanner());
            context.setState(new ProjectDetailScreen(projectId));
            return;
        }

        display.clearScreen();
        display.printLine("── AI Risk Summary — " + response.getProjectName() + " ────────────");
        display.printLine("");
        display.printLine(response.getSummary());
        display.printLine("");
        display.printLine("  Note: " + response.getDisclaimer());
        display.printLine("");

        display.prompt("[B] Back", context.getScanner());
        context.setState(new ProjectDetailScreen(projectId));
    }
}

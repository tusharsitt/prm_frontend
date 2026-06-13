package org.tushar.prm.frontend.screens.manager;

import org.tushar.prm.frontend.api.AiClient;
import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.ai.MatchedCandidate;
import org.tushar.prm.frontend.dto.ai.SkillMatchRequest;
import org.tushar.prm.frontend.dto.ai.SkillMatchResponse;

import java.util.List;

public class SkillMatchScreen implements ScreenState {

    private static final String ROW_FORMAT = "  %-4s %-20s %-30s %-10s %-10s";
    private static final String SEPARATOR = "  ──────────────────────────────────────────────────────────────────────────────────";

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("AI SKILL MATCH");

        final String projectInput = display.prompt("Enter Project ID (or B to go back): ", context.getScanner());
        if ("B".equalsIgnoreCase(projectInput.trim())) {
            context.setState(new AllocateResourceMenu());
            return;
        }

        final int projectId;
        try {
            projectId = Integer.parseInt(projectInput.trim());
        } catch (NumberFormatException e) {
            display.printError("Invalid Project ID.");
            pause();
            context.setState(new SkillMatchScreen());
            return;
        }

        display.printLine("");
        display.printLine("Describe your requirement in plain English:");
        final String requirement = display.prompt("> ", context.getScanner());

        if (requirement.trim().isEmpty()) {
            display.printError("Requirement cannot be empty.");
            pause();
            context.setState(new SkillMatchScreen());
            return;
        }

        display.printLine("");
        display.printLine("Searching... (AI matching in progress)");

        final AiClient aiClient = context.getApiFactory().getAiClient();
        final SkillMatchResponse response;
        try {
            response = aiClient.skillMatch(new SkillMatchRequest(projectId, requirement));
        } catch (ApiException e) {
            display.printError("AI Match failed: " + e.getMessage());
            pause();
            context.setState(new AllocateResourceMenu());
            return;
        }

        display.printLine("");
        display.printLine("  AI-MATCHED RESULTS");
        display.printLine(SEPARATOR);

        final List<MatchedCandidate> candidates = response.getCandidates();
        if (candidates == null || candidates.isEmpty()) {
            display.printLine("  No candidates matched the requirement.");
            display.printLine(SEPARATOR);
            display.prompt("Press Enter to go back...", context.getScanner());
            context.setState(new AllocateResourceMenu());
            return;
        }

        display.printLine(String.format(ROW_FORMAT, "#", "Name", "Reason snippet", "Alloc%", "Free%"));
        display.printLine(SEPARATOR);

        for (int i = 0; i < candidates.size(); i++) {
            MatchedCandidate c = candidates.get(i);
            display.printLine(String.format(ROW_FORMAT,
                    (i + 1),
                    truncate(c.getFullName(), 20),
                    truncate(c.getReason(), 30),
                    c.getSuggestedAllocationPercent(),
                    c.getFreeCapacityPercent()
            ));
            display.printLine("      " + c.getReason());
            display.printLine("");
        }

        display.printLine("  Note: " + response.getDisclaimer());
        display.printLine(SEPARATOR);

        while (true) {
            String selection = display.prompt("Select rank number to allocate (or 0 to search again, B to back): ", context.getScanner());
            if ("B".equalsIgnoreCase(selection.trim())) {
                context.setState(new AllocateResourceMenu());
                return;
            } else if ("0".equals(selection.trim())) {
                context.setState(new SkillMatchScreen());
                return;
            }

            try {
                int rank = Integer.parseInt(selection.trim());
                if (rank > 0 && rank <= candidates.size()) {
                    MatchedCandidate selected = candidates.get(rank - 1);
                    context.setState(new DirectAllocationScreen(projectId, selected.getUserId()));
                    return;
                } else {
                    display.printError("Invalid rank number.");
                }
            } catch (NumberFormatException e) {
                display.printError("Invalid input.");
            }
        }
    }

    private String truncate(String value, int maxLen) {
        if (value == null) return "";
        return value.length() <= maxLen ? value : value.substring(0, maxLen - 3) + "...";
    }

    private void pause() {
        try { Thread.sleep(1200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

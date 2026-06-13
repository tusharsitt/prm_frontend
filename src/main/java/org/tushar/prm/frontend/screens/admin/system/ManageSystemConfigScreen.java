package org.tushar.prm.frontend.screens.admin.system;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.api.SystemConfigClient;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.system.SystemConfigResponse;
import org.tushar.prm.frontend.screens.admin.AdminMenuScreen;

import java.util.List;

public class ManageSystemConfigScreen implements ScreenState {

    private static final String ROW_FORMAT = "%-30s %-20s %-15s %-30s";
    private static final String SEPARATOR = "──────────────────────────────────────────────────────────────────────────────────────────────────";

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("SYSTEM CONFIGURATION");

        final SystemConfigClient client = context.getApiFactory().getSystemConfigClient();
        final List<SystemConfigResponse> configs;

        try {
            configs = client.getAllConfigs();
        } catch (ApiException e) {
            display.printError("Failed to load configs: " + e.getMessage());
            pause();
            context.setState(new AdminMenuScreen());
            return;
        }

        displayTable(configs, display);

        display.printLine("");
        display.printLine("  1. Update Configuration");
        display.printLine("  2. Back");
        display.printLine("");

        final String input = display.prompt("Enter option: ", context.getScanner());
        switch (input.trim()) {
            case "1" -> context.setState(new UpdateSystemConfigScreen());
            case "2" -> context.setState(new AdminMenuScreen());
            default -> {
                display.printError("Invalid option.");
                pause();
                context.setState(new ManageSystemConfigScreen());
            }
        }
    }

    private void displayTable(List<SystemConfigResponse> configs, DisplayHandler display) {
        display.printLine(String.format(ROW_FORMAT, "Key", "Value", "Type", "Description"));
        display.printLine(SEPARATOR);

        if (configs.isEmpty()) {
            display.printLine("  (no configs found)");
        } else {
            for (SystemConfigResponse config : configs) {
                display.printLine(String.format(ROW_FORMAT,
                        truncate(config.getKey(), 30),
                        truncate(config.getValue(), 20),
                        config.getValueType() != null ? config.getValueType().name() : "N/A",
                        truncate(config.getDescription(), 30)
                ));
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
